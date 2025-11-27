package sa.telgram.bot.core.component.imp.StatusDispatcher;

import sa.telgram.bot.core.component.message.Message;

import java.util.*;

import static java.util.Objects.nonNull;

public class ControllerMapping {
    private final Matcher controllerMatcher;
    private final List<Matcher> methodMatchers = new ArrayList<>();

    public ControllerMapping(Matcher controllerMatcher) {
        this.controllerMatcher = controllerMatcher;
    }

    public void addMethodMatcher(Matcher matcher) {
        this.methodMatchers.add(matcher);
        Collections.sort(methodMatchers);
    }

    public Matcher firstMatch(Message message) {
        if (nonNull(controllerMatcher) && controllerMatcher.match(message))
            return methodMatchers.stream()
                                 .filter(matcher -> matcher.match(message))
                                 .findFirst()
                                 .orElse(null);
        return null;
    }
}
