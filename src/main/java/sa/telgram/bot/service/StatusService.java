package sa.telgram.bot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.core.component.Message;
import sa.telgram.bot.model.Status;
import sa.telgram.bot.repository.StatusRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StatusService implements sa.telgram.bot.core.component.StatusRepository {
    private final StatusRepository repository;

    @Value("${bot.controller.default}")
    private String DEFAULT;

    @Override
    public String getStatus(Message message) {
        Optional<Status> optional = repository.findById(message.getKey());
        return optional.isPresent() ? optional.get().getStatus() : DEFAULT;
    }

    @Override
    public void update(Message message) {
        Status s = repository.findById(message.getKey())
                             .orElse(Status.builder()
                                           .key(message.getKey())
                                           .status(message.getStatus())
                                           .build());
        s.setStatus(message.getStatus());
        repository.save(s);
    }
}
