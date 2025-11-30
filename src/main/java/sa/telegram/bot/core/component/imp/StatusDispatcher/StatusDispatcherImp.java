package sa.telegram.bot.core.component.imp.StatusDispatcher;

import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.AnnotationUtils;
import sa.telegram.bot.core.annotation.MessageMapping;
import sa.telegram.bot.core.annotation.TelegramBotController;
import sa.telegram.bot.core.component.StatusDispatcher;
import sa.telegram.bot.core.component.message.Message;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StatusDispatcherImp implements StatusDispatcher {

    private static final Logger log = LoggerFactory.getLogger(StatusDispatcherImp.class);
    private final List<ControllerMapping> handleMatchers = new ArrayList<>();
    private ApplicationContext applicationContext;
    private final ExecutorService executorService =
            Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2);

    @Override
    public void setApplicationContext(@NotNull ApplicationContext context) {
        this.applicationContext = context;
        initializeHandlers();
    }

    @SneakyThrows
    private void initializeHandlers() {
        log.info("Start StatusDispatcherImp.initializeHandlers");
        Map<String, Object> controllers =
                applicationContext.getBeansWithAnnotation(TelegramBotController.class);
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        for (Object controller : controllers.values()) {
            MessageMapping controllerMessageMapping = AnnotationUtils.findAnnotation(controller.getClass(), MessageMapping.class);
            HandleMatcher controllerMatcher = HandleMatcher.of(controllerMessageMapping);
            ControllerMapping controllerMapping = new ControllerMapping(controllerMatcher);
            handleMatchers.add(controllerMapping);
            Method[] methods = controller.getClass().getMethods();
            for (Method method : methods) {
                MessageMapping mapping =
                        AnnotationUtils.findAnnotation(method, MessageMapping.class);
                if (mapping != null) {
                    try {
                        MethodHandle methodHandle = lookup.unreflect(method).bindTo(controller);
                        HandleMatcher handleMatcher = HandleMatcher.of(mapping, methodHandle);
                        controllerMapping.addMethodMatcher(handleMatcher);
                        log.info("Initialized handler for method mapping :: {}", handleMatcher);
                    } catch (Exception e) {
                        log.warn("error while mapping state :: {}", e.getMessage());
                    }
                }
            }
        }
        Collections.sort(handleMatchers);
        log.info("End StatusDispatcherImp.initializeHandlers");
    }

    public void dispatch(Message message) {
        executorService.submit(() -> dispatchHelper(message));
    }

    private void dispatchHelper(Message message) {
        log.info("new message from [chat id = {}]",
                 message.getUpdate().hasMessage() ? message.getUpdate()
                                                           .getMessage()
                                                           .getChatId() : "no chat id");
        Optional<Matcher> methodMapping =
                handleMatchers.stream()
                              .map(mapping -> mapping.firstMatch(message))
                              .filter(Objects::nonNull)
                              .findFirst();
        log.info("methodMapping :: {}", methodMapping.orElse(null));
        if (methodMapping.isEmpty()) {
            log.error("No handle found for {}", message);
            return;
        }
        try {
            methodMapping.get().getHandle().invoke(message);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to invoke handle", e);
        }
    }
}