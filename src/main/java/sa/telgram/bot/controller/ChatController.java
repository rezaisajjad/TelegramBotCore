package sa.telgram.bot.controller;


import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import sa.telgram.bot.core.annotation.StatusMapping;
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

    @StatusMapping(value = "INITIAL_STATUS")
    public String h0(TelegramMessage message) throws TelegramApiException {
        handler(message);
        return "FIRST";
    }


    @StatusMapping(value = "FIRST")
    public String h1(TelegramMessage message) throws TelegramApiException {
        handler(message);
        return "SECOND";
    }

    @StatusMapping(value = "SECOND")
    public String h2(TelegramMessage message) {
        handler(message);
        return "THIRD";
    }

    @StatusMapping(value = "THIRD")
    public String h3(TelegramMessage message) {
        handler(message);
        return "FORTH";
    }

    @StatusMapping(value = "FORTH")
    public String h4(TelegramMessage message) {
        handler(message);
        return "INITIAL_STATUS";
    }

}
