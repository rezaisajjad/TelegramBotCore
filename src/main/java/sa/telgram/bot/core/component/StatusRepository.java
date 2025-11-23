package sa.telgram.bot.core.component;

public interface StatusRepository {
    String getStatus(Message message);

    void update(Message message);
}
