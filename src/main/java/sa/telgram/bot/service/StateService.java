package sa.telgram.bot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import sa.telgram.bot.core.component.message.Message;
import sa.telgram.bot.model.State;
import sa.telgram.bot.repository.StateRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StateService implements sa.telgram.bot.core.component.StateRepository {
    private final StateRepository repository;

    @Value("${bot.controller.default}")
    private String DEFAULT;

    @Override
    public String getState(String key) {
        Optional<State> optional = repository.findById(key);
        return optional.isPresent() ? optional.get().getState() : DEFAULT;
    }

    @Override
    public void update(String key, String state) {
        State s = repository.findById(key)
                            .orElse(State.builder()
                                         .key(key)
                                         .state(state)
                                         .build());
        s.setState(state);
        repository.save(s);
    }
}
