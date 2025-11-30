package sa.telgram.bot.core.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telgram.bot.core.component.StateManager;
import sa.telgram.bot.core.component.imp.StateManagerImp;

@Configuration
public class StatusRepositoryConfiguration {
    @ConditionalOnMissingBean
    @Bean
    public StateManager statusRepository() {
        return new StateManagerImp();
    }
}
