package sa.telegram.bot.core.component.message;

import org.telegram.telegrambots.meta.api.objects.Update;

public interface Message extends Roles, State {
    Update getUpdate();
}
