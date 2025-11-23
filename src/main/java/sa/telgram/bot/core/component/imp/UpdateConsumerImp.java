package sa.telgram.bot.core.component.imp;

import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.Message;
import sa.telgram.bot.core.component.MessageHandler;
import sa.telgram.bot.core.component.StatusDispatcher;
import sa.telgram.bot.core.model.TelegramMessage;

@RequiredArgsConstructor
public class UpdateConsumerImp implements LongPollingSingleThreadUpdateConsumer {
    private final StatusDispatcher dispatcher;
    private final MessageHandler messageHandler;

    @Override
    public void consume(Update update) {
        Message message = messageHandler.parse(update);
        dispatcher.dispatch(message);
        messageHandler.updateStatus(message);
    }
}
