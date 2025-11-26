package sa.telgram.bot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sa.telgram.bot.model.State;
import sa.telgram.bot.repository.StateRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StateService implements sa.telgram.bot.core.component.StateRepository {
    private final StateRepository repository;

    @Override
    public String getState(String key) {
        Optional<State> optional = repository.findById(key);
        return optional.map(State::getState).orElse(null);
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
