package sa.telegram.bot.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface MessageMapping {
    String state() default "";

    String message() default "";

    String messageRegex() default "";

    String callback() default "";

    String callbackRegex() default "";

    String[] roles() default {};

    int priority() default 0;
}
