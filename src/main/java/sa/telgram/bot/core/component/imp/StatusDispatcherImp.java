package sa.telgram.bot.core.component.imp;

import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.AnnotationUtils;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.annotation.MessageMapping;
import sa.telgram.bot.core.annotation.TelegramBotController;
import sa.telgram.bot.core.component.StatusDispatcher;
import sa.telgram.bot.core.component.message.Message;
import sa.telgram.bot.core.exception.MessageMappingException;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.util.*;
import java.util.regex.Pattern;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class StatusDispatcherImp implements StatusDispatcher {

    private static final Logger log = LoggerFactory.getLogger(StatusDispatcherImp.class);
    private final List<MethodMapping> methodMappings = new ArrayList<>();
    private ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(@NotNull ApplicationContext context) {
        this.applicationContext = context;
        initializeHandlers();
    }

    @SneakyThrows
    private void initializeHandlers() {
        log.info("Start StatusDispatcherImp.initializeHandlers");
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
                        methodMappings.add(MethodMapping.of(mapping, methodHandle));
                    } catch (Exception e) {
                        log.warn("error while mapping state :: {}",
                                 e.getMessage());
                    }
                }
            }
        }
        log.info("End StatusDispatcherImp.initializeHandlers");
    }

    public void dispatch(Message message) {
        Optional<MethodMapping> methodMapping= methodMappings.stream()
                                 .filter(mapping -> mapping.match(message))
                                 .findFirst();
        if (methodMapping.isEmpty()) {
            throw new IllegalArgumentException("No handle found for " + message.getState());
        }
        try {
            methodMapping.get().getHandle().invoke(message);
        } catch (Throwable e) {
            throw new RuntimeException("Failed to invoke handle", e);
        }
    }

}

class MethodMapping {
    private final String state;
    private final String[] roles;
    private final String messageFilter;
    private final Pattern messageRegex;
    private final String callbackFilter;
    private final Pattern callbackRegex;
    private final MethodHandle methodHandle;

    private MethodMapping(String state, String[] roles, String messageFilter, String messageRegex, String callbackFilter, String callbackRegex, MethodHandle methodHandle) {
        this.state = putStringNullIfBlank(state);
        this.roles = putArrayNullIfEmpty(roles);
        this.messageFilter = putStringNullIfBlank(messageFilter);
        this.messageRegex = putPatternNullIfBlank(messageRegex);
        this.callbackFilter = putStringNullIfBlank(callbackFilter);
        this.callbackRegex = putPatternNullIfBlank(callbackRegex);
        this.methodHandle = methodHandle;
        if (hasCallbackFilter() && hasMessageFilter())
            throw new MessageMappingException("both callback and message cannot be filled");
    }

    public static MethodMapping of(MessageMapping messageMapping, MethodHandle methodHandle) {
        return new MethodMapping(messageMapping.state(),
                                 messageMapping.roles(),
                                 messageMapping.message(),
                                 messageMapping.messageRegex(),
                                 messageMapping.callback(),
                                 messageMapping.callbackRegex(),
                                 methodHandle);
    }

    public boolean match(Message message) {
        if (!checkStateMatches(message)) return false;
        if (!checkHasRoles(message)) return false;
        Update update = message.getUpdate();
        if (!checkCallbackMatches(hasCallbackFilter(), update.hasCallbackQuery(), update)) return false;
        return checkMessageMatches(hasMessageFilter(), update.hasMessage(), update);
    }

    public MethodHandle getHandle() {
        return methodHandle;
    }

    private boolean checkCallbackMatches(boolean hasCallbackFilter, boolean hasCallbackQuery, Update update) {
        return hasCallbackFilter && hasCallbackQuery && !checkIfMatches(update.getMessage().getText(),
                                                              messageFilter,
                                                              messageRegex);
    }

    private boolean checkMessageMatches(boolean hasMessageFilter, boolean hasMessage, Update update) {
        return hasMessageFilter && hasMessage && !checkIfMatches(update.getCallbackQuery().getData(),
                                                                        messageFilter,
                                                                        messageRegex);
    }

    private boolean checkIfMatches(String text, String filter, Pattern regex) {
        return text.equals(filter) || regex.matcher(text).matches();
    }

    private boolean checkHasRoles(Message message) {
        if (isNull(roles)) return true;
        for (String role : roles)
            if (!message.hasRole(role))
                return false;
        return true;
    }

    private boolean checkStateMatches(Message message) {
        return !message.hasState() || message.getState().equals(state);
    }

    private boolean hasMessageFilter() {
        return nonNull(messageFilter) || nonNull(messageRegex);
    }

    private boolean hasCallbackFilter() {
        return nonNull(callbackFilter) || nonNull(callbackRegex);
    }

    private String putStringNullIfBlank(String string) {
        return string.isBlank() ? null : string.trim();
    }

    private String[] putArrayNullIfEmpty(String[] strings) {
        return Arrays.stream(strings)
                     .map(this::putStringNullIfBlank)
                     .filter(Objects::nonNull)
                     .toArray(String[]::new).length == 0 ? null : strings;
    }

    private Pattern putPatternNullIfBlank(String pattern) {
        var messageRegexString = putStringNullIfBlank(pattern);
        return isNull(messageRegexString) ? null : Pattern.compile(messageRegexString);
    }
}