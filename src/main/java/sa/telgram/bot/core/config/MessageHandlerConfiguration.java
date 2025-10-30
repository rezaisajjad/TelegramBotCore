package sa.telgram.bot.core.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telgram.bot.core.component.MessageHandler;
import sa.telgram.bot.core.component.StatusRepository;
import sa.telgram.bot.core.component.imp.MessageHandlerImp;

@Configuration
@RequiredArgsConstructor
public class MessageHandlerConfiguration {
    private final StatusRepository statusRepository;

    @ConditionalOnMissingBean
    @Bean
    MessageHandler messageHandler() {
        return new MessageHandlerImp(statusRepository);
    }
}
