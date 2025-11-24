package sa.telgram.bot.core.component.imp;

import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.message.Message;
import sa.telgram.bot.core.component.RoleManager;
import sa.telgram.bot.core.component.StateRepository;
import sa.telgram.bot.core.component.StatusDispatcher;
import sa.telgram.bot.core.model.TelegramMessage;

@RequiredArgsConstructor
public class UpdateConsumerImp implements LongPollingSingleThreadUpdateConsumer {
    private final StatusDispatcher dispatcher;
    private final StateRepository stateRepository;
    private final RoleManager roleManager;

    @Override
    public void consume(Update update) {
        dispatcher.dispatch(parse(update));
    }

    private Message parse(Update update)
    {
        return new TelegramMessage(update, stateRepository, roleManager);
    }
}
