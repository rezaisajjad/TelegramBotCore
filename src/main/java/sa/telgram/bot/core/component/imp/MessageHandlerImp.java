package sa.telgram.bot.core.component.imp;

import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.MessageHandler;
import sa.telgram.bot.core.component.StatusRepository;
import sa.telgram.bot.core.model.TelegramMessage;

@RequiredArgsConstructor
public class MessageHandlerImp implements MessageHandler {
    private final StatusRepository statusRepository;

    @Override
    public TelegramMessage parse(Update update) {
        return TelegramMessage.builder()
                              .update(update)
                              .status(statusRepository.getStatus(update))
                              .build();
    }

    @Override
    public void updateStatus(Update update, String status) {
        statusRepository.setStatus(update, status);
    }
}
