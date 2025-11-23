package sa.telgram.bot.core.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.Message;

@RequiredArgsConstructor
public class TelegramMessage implements Message {
    @Getter
    private final Update update;

    @Getter @Setter
    private String status;

    @Override
    public String getKey() {
        return update.getMessage().getChatId().toString();
    }
}