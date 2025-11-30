package sa.telegram.bot.core.component.imp;

import sa.telegram.bot.core.component.StateManager;

import java.util.HashMap;
import java.util.Map;

public class StateManagerImp implements StateManager {
    private final Map<String, String> statusMap = new HashMap<>();

    @Override
    public String getState(String key) {
        return statusMap.get(key);
    }

    @Override
    public void update(String key, String state) {
        statusMap.put(key, state);
    }
}
