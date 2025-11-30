package sa.telegram.bot.core.component.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;

@RequiredArgsConstructor
public class ApplicationRunnerImp implements org.springframework.boot.ApplicationRunner {
    private final TelegramBotsLongPollingApplication application;
    private final LongPollingUpdateConsumer updateConsumer;

    @Value("${bot.token}")
    private String TOKEN;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        application.registerBot(TOKEN, updateConsumer);
    }
}
