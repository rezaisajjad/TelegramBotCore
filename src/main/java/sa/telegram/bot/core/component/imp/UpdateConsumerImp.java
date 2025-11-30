package sa.telegram.bot.core.component.imp;

import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telegram.bot.core.component.RoleManager;
import sa.telegram.bot.core.component.StateManager;
import sa.telegram.bot.core.component.StatusDispatcher;
import sa.telegram.bot.core.component.message.Message;
import sa.telegram.bot.core.model.TelegramMessage;

@RequiredArgsConstructor
public class UpdateConsumerImp implements LongPollingSingleThreadUpdateConsumer {
    private final StatusDispatcher dispatcher;
    private final StateManager stateManager;
    private final RoleManager roleManager;

    @Override
    public void consume(Update update) {
        dispatcher.dispatch(parse(update));
    }

    private Message parse(Update update) {
        return new TelegramMessage(update, stateManager, roleManager);
    }
}
