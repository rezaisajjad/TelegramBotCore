package sa.telgram.bot.core.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telgram.bot.core.component.StateRepository;
import sa.telgram.bot.core.component.imp.StateRepositoryImp;

@Configuration
public class StatusRepositoryConfiguration {
    @ConditionalOnMissingBean
    @Bean
    public StateRepository statusRepository() {
        return new StateRepositoryImp();
    }
}
