package sa.telgram.bot.core.component;

import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.model.TelegramMessage;

public interface MessageHandler {
    TelegramMessage parse(Update update);

    void updateStatus(Update update, String status);
}
