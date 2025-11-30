package sa.telegram.bot.core.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Configuration
public class TelegramClientConfiguration {
    @Value("${bot.token}")
    String TOKEN;

    @ConditionalOnMissingBean
    @Bean
    public TelegramClient telegramClient() {
        return new OkHttpTelegramClient(TOKEN);
    }
}
