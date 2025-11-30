package sa.telegram.bot.controller;


import lombok.SneakyThrows;
import org.modelmapper.ModelMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import sa.telegram.bot.core.annotation.MessageMapping;
import sa.telegram.bot.core.annotation.TelegramBotController;
import sa.telegram.bot.core.component.message.Message;
import sa.telegram.bot.model.User;
import sa.telegram.bot.service.RoleService;
import sa.telegram.bot.service.UserService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@TelegramBotController
@MessageMapping
public record ChatController(TelegramClient bot,
                             RoleService roleService,
                             UserService userService,
                             ModelMapper modelMapper) {
    private static final List<Long> timerIds = new ArrayList<>();

    @MessageMapping(message = "add timer")
    public void addTimer(Message message) throws TelegramApiException {
        timerIds.add(message.getUpdate().getMessage().getChatId());
    }

    @MessageMapping(message = "remove timer")
    public void removeTimer(Message message) throws TelegramApiException {
        timerIds.remove(message.getUpdate().getMessage().getChatId());
    }

    @Scheduled(cron = "0 * * * * *")
    public  void sendTimer(){
        timerIds.parallelStream().forEach(id -> sendMessage(id, ""));
    }

    @SneakyThrows
    private void sendMessage(Long id ,String text){
        bot.execute(SendMessage.builder()
                               .chatId(id)
                               .text(LocalDateTime.now()
                                                  .format(DateTimeFormatter.ofPattern(
                                                          "yyyy-MM-dd\nHH:mm:ss")))
                               .build());
    }

    @MessageMapping(priority = 1000)
    public void invalid(Message message) throws TelegramApiException {
        Update update = message.getUpdate();
        if(update.hasMessage())
            userService.saveOrUpdate(modelMapper.map(update.getMessage().getFrom(), User.class));

        sendMessage(update.getMessage().getChatId(), update.getMessage().getText());
    }

    @MessageMapping(message = "set admin")
    public void handle1(Message message) throws TelegramApiException {
        var added = roleService.setRoleIfNotExist(message.getRoleKey(), "ADMIN");
        sendMessage(message.getUpdate().getMessage().getChatId(),
                    added ? "admin is set" : "failed admin is already set");
    }

}
