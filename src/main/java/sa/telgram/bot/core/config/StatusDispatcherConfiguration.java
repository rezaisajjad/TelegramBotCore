package sa.telgram.bot.core.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telgram.bot.core.component.StatusDispatcher;
import sa.telgram.bot.core.component.imp.StatusDispatcher.StatusDispatcherImp;

@Configuration
public class StatusDispatcherConfiguration {
    @ConditionalOnMissingBean
    @Bean
    StatusDispatcher statusDispatcher() {
        return new StatusDispatcherImp();
    }
}
