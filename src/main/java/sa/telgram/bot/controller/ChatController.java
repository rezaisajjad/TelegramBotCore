package sa.telgram.bot.controller;


import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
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
                                         .getText() + "\n" + message.getStatus() + "\n" + LocalDateTime.now())
                             .build();
        bot.execute(run);
    }

    @MessageMapping(status = "INITIAL_STATUS")
    public void h0(TelegramMessage message) {
        handler(message);
        message.setStatus("FIRST");
    }


    @MessageMapping(status = "FIRST")
    public void h1(TelegramMessage message) {
        handler(message);
        message.setStatus("SECOND");
    }

    @MessageMapping(status = "SECOND")
    public void h2(TelegramMessage message) {
        handler(message);
        message.setStatus("THIRD");
    }

    @MessageMapping(status = "THIRD")
    public void h3(TelegramMessage message) {
        handler(message);
        message.setStatus("FORTH");
    }

    @MessageMapping(status = "FORTH")
    public void h4(TelegramMessage message) {
        handler(message);
        message.setStatus("INITIAL_STATUS");
    }

}
