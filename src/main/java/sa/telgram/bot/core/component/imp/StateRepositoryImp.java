package sa.telgram.bot.core.component.imp;

import sa.telgram.bot.core.component.StateRepository;

import java.util.HashMap;
import java.util.Map;

public class StateRepositoryImp implements StateRepository {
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
