package sa.telegram.bot.core.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telegram.bot.core.component.RoleManager;
import sa.telegram.bot.core.component.StateManager;

@RequiredArgsConstructor
public class TelegramMessage extends TelegramMessageAbs {
    @Getter
    private final Update update;

    private final StateManager stateManager;

    private final RoleManager roleManager;

    @Override
    public String getStateKey() {
        return update.getMessage().getChatId().toString();
    }

    @Override
    public String getRoleKey() {
        return update.getMessage().getChatId().toString();
    }

    StateManager getStateManager() {
        return stateManager;
    }

    @Override
    RoleManager getRoleManager() {
        return roleManager;
    }
}