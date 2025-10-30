package sa.telgram.bot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telgram.bot.model.Status;
import sa.telgram.bot.repository.StatusRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StatusService implements sa.telgram.bot.core.component.StatusRepository {
    private final StatusRepository repository;

    @Value("${bot.controller.default}")
    private String DEFAULT;

    private Long getId(Update update) {
        return update.getMessage().getChat().getId();
    }

    @Override
    public String getStatus(Update update) {
        Optional<Status> optional = repository.findById(getId(update));
        return optional.isPresent() ? optional.get().getStatus() : DEFAULT;
    }

    @Override
    public void setStatus(Update update, String status) {
        Status s = repository.findById(getId(update))
                                       .orElse(Status.builder()
                                                     .id(getId(update))
                                                     .status(status)
                                                     .build());
        s.setStatus(status);
        repository.save(s);
    }
}
