package sa.telegram.bot.controller;


import org.springframework.scheduling.annotation.Scheduled;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import sa.telegram.bot.core.annotation.MessageMapping;
import sa.telegram.bot.core.annotation.TelegramBotController;
import sa.telegram.bot.core.component.message.Message;
import sa.telegram.bot.service.RoleService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@TelegramBotController
@MessageMapping
public record ChatController(TelegramClient bot, RoleService roleService) {

    @Scheduled(cron = "*/10 * * * * *")
    public void sendMessage() throws TelegramApiException {
        bot.execute(SendMessage.builder()
                               .chatId(83940901L)
                               .text(LocalDateTime.now()
                                                  .format(DateTimeFormatter.ofPattern(
                                                          "yyyy-MM-dd\nHH:mm:ss")))
                               .build());
    }

    @MessageMapping(message = "set admin")
    public void handle1(Message message) throws TelegramApiException {
        var added = roleService.setRoleIfNotExist(message.getRoleKey(), "ADMIN");


        bot.execute(SendMessage.builder()
                               .chatId(message.getUpdate().getMessage().getChatId())
                               .text(added ? "admin is set" : "failed admin is already set" + "\n" +
                                     LocalDateTime.now()
                                                  .format(DateTimeFormatter.ofPattern(
                                                          "yyyy-MM-dd\nHH:mm:ss")))
                               .build());
        System.out.println("\t" + message.getUpdate().getMessage().getText());
    }

}
