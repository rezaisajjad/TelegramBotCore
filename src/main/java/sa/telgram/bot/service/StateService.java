package sa.telgram.bot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sa.telgram.bot.core.component.StateManager;
import sa.telgram.bot.model.State;
import sa.telgram.bot.repository.StateRepository;

@Service
@RequiredArgsConstructor
public class StateService implements StateManager {
    private final StateRepository stateRepository;

    @Override
    public String getState(String key) {
        return stateRepository.findById(key)
                              .map(State::getState)
                              .orElse(null);
    }

    @Override
    public void update(String key, String state) {
        State s = getOrCreateState(key, state);
        s.setState(state);
        stateRepository.save(s);
    }

    private State getOrCreateState(String key, String state) {
        return stateRepository.findById(key)
                              .orElse(State.builder()
                                           .key(key)
                                           .state(state)
                                           .build());
    }
}
