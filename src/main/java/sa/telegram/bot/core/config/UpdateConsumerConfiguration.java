package sa.telegram.bot.core.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import sa.telegram.bot.core.component.RoleManager;
import sa.telegram.bot.core.component.StateManager;
import sa.telegram.bot.core.component.StatusDispatcher;
import sa.telegram.bot.core.component.imp.UpdateConsumerImp;


@Configuration
@RequiredArgsConstructor
public class UpdateConsumerConfiguration {
    private final StatusDispatcher dispatcher;
    private final StateManager stateManager;
    private final RoleManager roleManager;

    @ConditionalOnMissingBean
    @Bean
    public LongPollingUpdateConsumer updateConsumer() {
        return new UpdateConsumerImp(dispatcher, stateManager, roleManager);
    }
}
