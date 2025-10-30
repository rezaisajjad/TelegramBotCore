package sa.telgram.bot.core.component.imp;

import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.AnnotationUtils;
import sa.telgram.bot.core.annotation.StatusMapping;
import sa.telgram.bot.core.annotation.TelegramBotController;
import sa.telgram.bot.core.component.StatusDispatcher;
import sa.telgram.bot.core.model.TelegramMessage;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class StatusDispatcherImp implements StatusDispatcher {

    private static final Logger log = LoggerFactory.getLogger(StatusDispatcherImp.class);
    private final Map<String, MethodHandle> handlers = new HashMap<>();
    private ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext context) {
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
                StatusMapping mapping = AnnotationUtils.findAnnotation(method, StatusMapping.class);
                if (mapping != null) {
                    try {
                        MethodHandle methodHandle = lookup.unreflect(method).bindTo(controller);
                        handlers.put(mapping.value(), methodHandle);
                        log.info("status mapped :: {}", mapping.value());
                    } catch (Exception e) {
                        log.warn("error while mapping status :: {} :: {}",
                                 mapping.value(),
                                 e.getMessage());
                    }
                }
            }
        }
        log.info("End StatusDispatcherImp.initializeHandlers");
    }

    public String dispatch(TelegramMessage message) {
        MethodHandle handler = handlers.get(message.getStatus());
        if (handler == null) {
            throw new IllegalArgumentException("No handler found for " + message.getStatus());
        }
        try {
            return (String) handler.invoke(message);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to invoke handler", e);
        }
    }
}
