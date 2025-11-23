package sa.telgram.bot.core.component;

import org.telegram.telegrambots.meta.api.objects.Update;

public interface Message {
    Update getUpdate();
    String getKey();
    String getStatus();
    void setStatus(String status);
}
