package sa.telegram.bot.core.component;

import org.springframework.context.ApplicationContextAware;
import sa.telegram.bot.core.component.message.Message;

public interface StatusDispatcher extends ApplicationContextAware {
    void dispatch(Message message);
}
