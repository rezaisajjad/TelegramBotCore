package sa.telgram.bot.core.component.imp;

import org.springframework.beans.factory.annotation.Value;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.Message;
import sa.telgram.bot.core.component.StatusRepository;

import java.util.HashMap;
import java.util.Map;

public class StatusRepositoryImp implements StatusRepository {
    private final Map<String, String> statusMap = new HashMap<>();

    @Value("${bot.controller.default}")
    private String DEFAULT;

    @Override
    public String getStatus(Message message) {
        return statusMap.getOrDefault(message.getKey(), DEFAULT);
    }

    @Override
    public void update(Message message) {
        statusMap.put(message.getKey(), message.getStatus());
    }
}
