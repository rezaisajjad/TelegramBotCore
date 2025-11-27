package sa.telgram.bot.core.component.imp.StatusDispatcher;

import lombok.ToString;
import org.jetbrains.annotations.NotNull;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.annotation.MessageMapping;
import sa.telgram.bot.core.component.message.Message;
import sa.telgram.bot.core.exception.MessageMappingException;

import java.lang.invoke.MethodHandle;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Pattern;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

@ToString
public class HandleMatcher implements Matcher {
    private final String state;
    private final String[] roles;
    private final String messageFilter;
    private final Pattern messageRegex;
    private final String callbackFilter;
    private final Pattern callbackRegex;
    private final Integer priority;
    private final MethodHandle methodHandle;

    private HandleMatcher(String state, String[] roles, String messageFilter, String messageRegex,
                          String callbackFilter, String callbackRegex, Integer priority, MethodHandle methodHandle) {
        this.state = putStringNullIfBlank(state);
        this.roles = putArrayNullIfEmpty(roles);
        this.messageFilter = putStringNullIfBlank(messageFilter);
        this.messageRegex = putPatternNullIfBlank(messageRegex);
        this.callbackFilter = putStringNullIfBlank(callbackFilter);
        this.callbackRegex = putPatternNullIfBlank(callbackRegex);
        this.priority = priority;
        this.methodHandle = methodHandle;
        if (hasCallbackFilter() && hasMessageFilter())
            throw new MessageMappingException("both callback and message cannot be filled");
    }

    public static HandleMatcher of(MessageMapping messageMapping) {
        return HandleMatcher.of(messageMapping, null);
    }

    public static HandleMatcher of(MessageMapping messageMapping, MethodHandle methodHandle) {
        return new HandleMatcher(messageMapping.state(),
                                 messageMapping.roles(),
                                 messageMapping.message(),
                                 messageMapping.messageRegex(),
                                 messageMapping.callback(),
                                 messageMapping.callbackRegex(),
                                 messageMapping.priority(),
                                 methodHandle);
    }

    @Override
    public boolean match(Message message) {
        Update update = message.getUpdate();
        return checkStateMatches(message) &&
               checkHasRoles(message) &&
               checkCallbackMatches(hasCallbackFilter(), update.hasCallbackQuery(), update) &&
               checkMessageMatches(hasMessageFilter(), update.hasMessage(), update);
    }

    @Override
    public int getPriority() {
        return priority;
    }

    public MethodHandle getHandle() {
        return methodHandle;
    }

    private boolean checkCallbackMatches(boolean hasCallbackFilter, boolean hasCallbackQuery,
                                         Update update) {
        return !hasCallbackFilter ||
               (hasCallbackQuery &&
                checkIfMatches(update.getCallbackQuery().getData(), callbackFilter, callbackRegex));
    }

    private boolean checkMessageMatches(boolean hasMessageFilter, boolean hasMessage,
                                        Update update) {
        return !hasMessageFilter ||
               (hasMessage &&
                checkIfMatches(update.getMessage().getText(), messageFilter, messageRegex));
    }

    private boolean checkIfMatches(String text, String filter, Pattern regex) {
        return (nonNull(text) && text.equals(filter)) ||
               (nonNull(regex) && regex.matcher(text).matches());
    }

    private boolean checkHasRoles(Message message) {
        if (isNull(roles)) return true;
        for (String role : roles)
            if (!message.hasRole(role))
                return false;
        return true;
    }

    private boolean checkStateMatches(Message message) {
        return (!message.hasState() && isNull(state)) ||
               (message.hasState() && message.getState().equals(state));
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