package sa.telgram.bot.core.component;

import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.message.Message;

public interface MessageHandler {
    Message parse(Update update);

    void updateStatus(Message message);
}
