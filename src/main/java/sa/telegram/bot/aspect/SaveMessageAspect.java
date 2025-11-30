package sa.telegram.bot.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import sa.telegram.bot.core.component.message.Message;
import sa.telegram.bot.model.User;
import sa.telegram.bot.service.UserService;

@Aspect
@Component
@RequiredArgsConstructor
public class SaveMessageAspect {
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Before("@annotation(sa.telegram.bot.core.annotation.MessageMapping)")
    public void logBeforeExecution(JoinPoint joinPoint) {
        Message message = (Message) joinPoint.getArgs()[0];
        Update update = message.getUpdate();
        if(update.hasMessage())
            userService.saveOrUpdate(modelMapper.map(update.getMessage().getFrom(), User.class));
    }
}
