package sa.telegram.bot.controller;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import sa.telegram.bot.core.annotation.MessageMapping;
import sa.telegram.bot.core.annotation.TelegramBotController;
import sa.telegram.bot.core.component.message.Message;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@TelegramBotController
@MessageMapping(priority = -1, roles = {"ADMIN"})
public record AdminController(TelegramClient bot){
    @MessageMapping(message = "check admin")
    public void checkIfAdmin(Message message) throws TelegramApiException {
        bot.execute(SendMessage.builder()
                               .chatId(message.getUpdate().getMessage().getChatId())
                               .text("checkIfAdmin ::->:: you are admin\n" +
                                     LocalDateTime.now()
                                                  .format(DateTimeFormatter.ofPattern(
                                                          "yyyy-MM-dd\nHH:mm:ss")))
                               .build());
    }
}
