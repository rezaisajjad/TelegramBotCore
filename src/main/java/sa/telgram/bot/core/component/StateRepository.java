package sa.telgram.bot.core.component;

import sa.telgram.bot.core.component.message.Message;

public interface StateRepository {
    String getState(String key);

    void update(String key, String state);
}
