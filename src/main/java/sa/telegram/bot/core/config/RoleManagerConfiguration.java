package sa.telegram.bot.core.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sa.telegram.bot.core.component.RoleManager;
import sa.telegram.bot.core.component.StateManager;
import sa.telegram.bot.core.component.StatusDispatcher;
import sa.telegram.bot.core.component.imp.RoleManagerImp;

@Configuration
@RequiredArgsConstructor
public class RoleManagerConfiguration {
    private final StatusDispatcher dispatcher;
    private final StateManager stateManager;

    @ConditionalOnMissingBean
    @Bean
    public RoleManager roleManager() {
        return new RoleManagerImp();
    }
}
