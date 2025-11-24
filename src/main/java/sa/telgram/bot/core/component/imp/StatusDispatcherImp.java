package sa.telgram.bot.core.component.imp;

import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.AnnotationUtils;
import sa.telgram.bot.core.annotation.MessageMapping;
import sa.telgram.bot.core.annotation.TelegramBotController;
import sa.telgram.bot.core.component.message.Message;
import sa.telgram.bot.core.component.StatusDispatcher;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class StatusDispatcherImp implements StatusDispatcher {

    private static final Logger log = LoggerFactory.getLogger(StatusDispatcherImp.class);
    private final Map<String, MethodHandle> handles = new HashMap<>();
    private ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(@NotNull ApplicationContext context) {
        this.applicationContext = context;
        initializeHandlers();
    }

    @SneakyThrows
    private void initializeHandlers() {
        log.info("Running StatusDispatcherImp.initializeHandlers");
        Map<String, Object> controllers = applicationContext.getBeansWithAnnotation(
                TelegramBotController.class);
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        for (Object controller : controllers.values()) {
            Method[] methods = controller.getClass().getMethods();
            for (Method method : methods) {
                MessageMapping mapping = AnnotationUtils.findAnnotation(method, MessageMapping.class);
                if (mapping != null) {
                    try {
                        MethodHandle methodHandle = lookup.unreflect(method).bindTo(controller);
                        handles.put(mapping.state(), methodHandle);
                        log.info("state mapped :: {}", mapping.state());
                    } catch (Exception e) {
                        log.warn("error while mapping state :: {} :: {}",
                                 mapping.state(),
                                 e.getMessage());
                    }
                }
            }
        }
        log.info("End StatusDispatcherImp.initializeHandlers");
    }

    public void dispatch(Message message) {
        MethodHandle handle = handles.get(message.getState());
        if (handle == null) {
            throw new IllegalArgumentException("No handle found for " + message.getState());
        }
        try {
            handle.invoke(message);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to invoke handle", e);
        }
    }
}