package sa.telgram.bot.core.component.imp;

import org.springframework.beans.factory.annotation.Value;
import sa.telgram.bot.core.component.message.Message;
import sa.telgram.bot.core.component.StateRepository;

import java.util.HashMap;
import java.util.Map;

public class StateRepositoryImp implements StateRepository {
    private final Map<String, String> statusMap = new HashMap<>();

    @Value("${bot.controller.default}")
    private String DEFAULT;

    @Override
    public String getState(String key) {
        return statusMap.getOrDefault(key, DEFAULT);
    }

    @Override
    public void update(String key, String state) {
        statusMap.put(key, state);
    }
}
