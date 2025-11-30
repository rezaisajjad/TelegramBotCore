package sa.telegram.bot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sa.telegram.bot.core.component.StateManager;
import sa.telegram.bot.model.State;
import sa.telegram.bot.repository.StateRepository;

@Service
@RequiredArgsConstructor
public class StateService implements StateManager {
    private final StateRepository stateRepository;

    @Override
    @Transactional(readOnly = true)
    public String getState(String key) {
        return stateRepository.findById(key)
                              .map(State::getState)
                              .orElse(null);
    }

    @Override
    @Transactional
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
