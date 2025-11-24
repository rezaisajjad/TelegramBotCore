package sa.telgram.bot.core.component;

import sa.telgram.bot.core.component.message.Message;

import java.util.List;
import java.util.Set;

public interface RoleManager {
    Set<String> getRoles(String key);

    void addRole(String key, String role);

    void addRoles(String key, List<String> roles);

    void removeRole(String key, String role);

    void removeRoles(String key, List<String> roles);

    boolean hasRole(String key, String role);

    void update(Message message);
}
