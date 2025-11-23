package sa.telgram.bot.core.component;

import org.springframework.context.ApplicationContextAware;

public interface StatusDispatcher extends ApplicationContextAware {
    void dispatch(Message message);
}
