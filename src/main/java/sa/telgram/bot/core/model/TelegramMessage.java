package sa.telgram.bot.core.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.RoleManager;
import sa.telgram.bot.core.component.StateRepository;

@RequiredArgsConstructor
public class TelegramMessage extends TelegramMessageAbs {
    @Getter
    private final Update update;

    private final StateRepository stateRepository;

    private final RoleManager roleManager;

    @Override
    public String getStateKey() {
        return update.getMessage().getChatId().toString();
    }

    @Override
    public String getRoleKey() {
        return update.getMessage().getChatId().toString();
    }

    @Override
    StateRepository getStateRepository() {
        return stateRepository;
    }

    @Override
    RoleManager getRoleManager() {
        return roleManager;
    }
}