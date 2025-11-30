package sa.telegram.bot.core.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telegram.bot.core.component.StatusDispatcher;
import sa.telegram.bot.core.component.imp.StatusDispatcher.StatusDispatcherImp;

@Configuration
public class StatusDispatcherConfiguration {
    @ConditionalOnMissingBean
    @Bean
    StatusDispatcher statusDispatcher() {
        return new StatusDispatcherImp();
    }
}
