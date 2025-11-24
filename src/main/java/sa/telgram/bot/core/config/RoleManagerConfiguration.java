package sa.telgram.bot.core.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telgram.bot.core.component.RoleManager;
import sa.telgram.bot.core.component.StateRepository;
import sa.telgram.bot.core.component.StatusDispatcher;
import sa.telgram.bot.core.component.imp.RoleManagerImp;

@Configuration
@RequiredArgsConstructor
public class RoleManagerConfiguration {
    private final StatusDispatcher dispatcher;
    private final StateRepository stateRepository;

    @ConditionalOnMissingBean
    @Bean
    public RoleManager roleManager() {
        return new RoleManagerImp();
    }
}
