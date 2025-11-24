package sa.telgram.bot.core.component;

public interface StateRepository {
    String getState(Message message);

    void update(Message message);
}
