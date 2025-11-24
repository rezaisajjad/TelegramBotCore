package sa.telgram.bot.core.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import sa.telgram.bot.core.component.MessageHandler;
import sa.telgram.bot.core.component.RoleManager;
import sa.telgram.bot.core.component.StateRepository;
import sa.telgram.bot.core.component.StatusDispatcher;
import sa.telgram.bot.core.component.imp.UpdateConsumerImp;


@Configuration
@RequiredArgsConstructor
public class UpdateConsumerConfiguration {
    private final StatusDispatcher dispatcher;
    private final StateRepository stateRepository;
    private final RoleManager roleManager;

    @ConditionalOnMissingBean
    @Bean
    public LongPollingUpdateConsumer updateConsumer() {
        return new UpdateConsumerImp(dispatcher, stateRepository, roleManager);
    }
}
