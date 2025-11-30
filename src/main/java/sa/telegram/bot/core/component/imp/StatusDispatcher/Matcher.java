package sa.telegram.bot.core.component.imp.StatusDispatcher;

import org.jetbrains.annotations.NotNull;
import sa.telegram.bot.core.component.message.Message;

import java.lang.invoke.MethodHandle;

public interface Matcher extends Comparable<Matcher>{
    boolean match(Message message);

    int getPriority();

    MethodHandle getHandle();

    @Override
    default int compareTo(@NotNull Matcher o) {
        return Integer.compare(this.getPriority(), o.getPriority());
    }
}
