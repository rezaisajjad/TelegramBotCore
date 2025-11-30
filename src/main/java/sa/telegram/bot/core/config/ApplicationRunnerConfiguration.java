package sa.telegram.bot.core.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import sa.telegram.bot.core.component.imp.ApplicationRunnerImp;

@Configuration
@RequiredArgsConstructor
public class ApplicationRunnerConfiguration {
    private final TelegramBotsLongPollingApplication application;
    private final LongPollingUpdateConsumer updateConsumer;

    @ConditionalOnMissingBean
    @Bean
    ApplicationRunner applicationRunner() {
        return new ApplicationRunnerImp(application, updateConsumer);
    }
}
