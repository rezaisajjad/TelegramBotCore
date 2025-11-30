package sa.telgram.bot.controller;


import lombok.SneakyThrows;
import org.springframework.scheduling.annotation.Scheduled;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendDocument;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import sa.telgram.bot.core.annotation.MessageMapping;
import sa.telgram.bot.core.annotation.TelegramBotController;
import sa.telgram.bot.core.model.TelegramMessage;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@TelegramBotController
public record ChatController(TelegramClient bot) {

    @SneakyThrows
    void handler(TelegramMessage message, String functionName) {
        var update = message.getUpdate();
        var run = SendMessage.builder()
                             .chatId(update.getMessage().getChatId())
                             .text(update.getMessage()
                                         .getText() + "\n" + message.getState() + "\n" + LocalDateTime.now() + "\n" + message.getRoles() + "\n" + functionName)
                             .build();
        bot.execute(run);
    }

    @Scheduled(cron = "0 * * * * *")
    public void sendMessage() throws TelegramApiException {
        bot.execute(SendMessage.builder()
                               .chatId(83940901L)
                               .text(LocalDateTime.now()
                                                  .format(DateTimeFormatter.ofPattern(
                                                          "yyyy-MM-dd\nHH:mm:ss")))
                               .build());
    }
}
