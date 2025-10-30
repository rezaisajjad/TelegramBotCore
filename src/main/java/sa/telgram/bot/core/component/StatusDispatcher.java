package sa.telgram.bot.core.component;

import org.springframework.context.ApplicationContextAware;
import sa.telgram.bot.core.model.TelegramMessage;

public interface StatusDispatcher extends ApplicationContextAware {
    String dispatch(TelegramMessage message);
}
