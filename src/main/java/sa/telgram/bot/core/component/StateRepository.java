package sa.telgram.bot.core.component;

public interface StateRepository {
    String getState(String key);

    void update(String key, String state);
}
