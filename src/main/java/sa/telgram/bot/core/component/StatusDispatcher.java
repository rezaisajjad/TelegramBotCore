package sa.telgram.bot.core.component;

import org.springframework.context.ApplicationContextAware;
import sa.telgram.bot.core.component.message.Message;

public interface StatusDispatcher extends ApplicationContextAware {
    void dispatch(Message message);
}
