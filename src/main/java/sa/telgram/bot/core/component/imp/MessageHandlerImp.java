package sa.telgram.bot.core.component.imp;

import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.Message;
import sa.telgram.bot.core.component.MessageHandler;
import sa.telgram.bot.core.component.StatusRepository;
import sa.telgram.bot.core.model.TelegramMessage;

@RequiredArgsConstructor
public class MessageHandlerImp implements MessageHandler {
    private final StatusRepository statusRepository;

    @Override
    public Message parse(Update update) {
        Message message = new TelegramMessage(update);
        message.setStatus(statusRepository.getStatus(message));
        return message;
    }

    @Override
    public void updateStatus(Message message) {
        statusRepository.update(message);
    }
}
