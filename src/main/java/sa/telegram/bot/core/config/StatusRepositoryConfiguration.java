package sa.telegram.bot.core.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telegram.bot.core.component.StateManager;
import sa.telegram.bot.core.component.imp.StateManagerImp;

@Configuration
public class StatusRepositoryConfiguration {
    @ConditionalOnMissingBean
    @Bean
    public StateManager statusRepository() {
        return new StateManagerImp();
    }
}
