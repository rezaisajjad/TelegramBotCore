package sa.telgram.bot.controller;


import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import sa.telgram.bot.core.annotation.MessageMapping;
import sa.telgram.bot.core.annotation.TelegramBotController;
import sa.telgram.bot.core.model.TelegramMessage;

import java.time.LocalDateTime;

@TelegramBotController
@RequiredArgsConstructor
public class ChatController {
    private final TelegramClient bot;

    @SneakyThrows
    void handler(TelegramMessage message) {
        var update = message.getUpdate();
        var run = SendMessage.builder()
                             .chatId(update.getMessage().getChatId())
                             .text(update.getMessage()
                                         .getText() + "\n" + message.getState() + "\n" + LocalDateTime.now() + "\n" + message.getRoles())
                             .build();
        bot.execute(run);
    }

    @MessageMapping(state = "INITIAL_STATUS")
    public void h0(TelegramMessage message) {
        handler(message);
        message.setState("FIRST");
    }


    @MessageMapping(state = "FIRST")
    public void h1(TelegramMessage message) {
        handler(message);
        message.setState("SECOND");
        message.addRole("SECOND");
    }

    @MessageMapping(state = "SECOND")
    public void h2(TelegramMessage message) {
        handler(message);
        message.setState("THIRD");
        message.addRole("THIRD");
    }

    @MessageMapping(state = "THIRD")
    public void h3(TelegramMessage message) {
        handler(message);
        message.setState("FORTH");
        message.removeRole("THIRD");
    }

    @MessageMapping(state = "FORTH")
    public void h4(TelegramMessage message) {
        handler(message);
        message.setState("INITIAL_STATUS");
    }

}
