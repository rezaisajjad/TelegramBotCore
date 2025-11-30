package sa.telgram.bot.core.component;

public interface StateManager {
    String getState(String key);

    void update(String key, String state);
}
