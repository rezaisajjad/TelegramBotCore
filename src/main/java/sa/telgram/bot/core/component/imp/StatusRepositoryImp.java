package sa.telgram.bot.core.component.imp;

import org.springframework.beans.factory.annotation.Value;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.StatusRepository;

import java.util.HashMap;
import java.util.Map;

public class StatusRepositoryImp implements StatusRepository {
    private final Map<Long, String> statusMap = new HashMap<>();

    @Value("${bot.controller.default}")
    private String DEFAULT;

    @Override
    public String getStatus(Update update) {
        String status = statusMap.get(update.getMessage().getChatId());
        return status == null ? DEFAULT : status;
    }

    @Override
    public void setStatus(Update update, String status) {
        statusMap.put(update.getMessage().getFrom().getId(), status);
    }
}
