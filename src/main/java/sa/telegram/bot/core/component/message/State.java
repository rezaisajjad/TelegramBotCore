package sa.telegram.bot.core.component.message;

public interface State {
    String getStateKey();

    String getState();

    void setState(String state);

    boolean hasState();
}
