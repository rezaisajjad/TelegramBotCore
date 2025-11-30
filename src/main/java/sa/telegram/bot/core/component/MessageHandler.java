package sa.telegram.bot.core.component;

import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telegram.bot.core.component.message.Message;

public interface MessageHandler {
    Message parse(Update update);

    void updateStatus(Message message);
}
