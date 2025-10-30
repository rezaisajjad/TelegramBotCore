package sa.telgram.bot.core.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telgram.bot.core.component.StatusRepository;
import sa.telgram.bot.core.component.imp.StatusRepositoryImp;

@Configuration
public class StatusRepositoryConfiguration {
    @ConditionalOnMissingBean
    @Bean
    public StatusRepository statusRepository() {
        return new StatusRepositoryImp();
    }
}
