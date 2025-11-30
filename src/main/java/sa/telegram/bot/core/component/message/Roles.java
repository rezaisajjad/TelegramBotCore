package sa.telegram.bot.core.component.message;

import java.util.List;
import java.util.Set;

public interface Roles {
    String getRoleKey();

    Set<String> getRoles();

    void addRole(String role);

    void addRoles(List<String> roles);

    void removeRole(String role);

    void removeRoles(List<String> roles);

    boolean hasRole(String role);
}
