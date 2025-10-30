package sa.telgram.bot.core.component;

import org.telegram.telegrambots.meta.api.objects.Update;

public interface StatusRepository {
    String getStatus(Update update);

    void setStatus(Update update, String status);
}
