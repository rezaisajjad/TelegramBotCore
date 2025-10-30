package sa.telgram.bot.core.model;

import lombok.Builder;
import lombok.Data;
import org.telegram.telegrambots.meta.api.objects.Update;

@Builder
@Data
public class TelegramMessage {
    private Update update;
    private String status;
}