package sa.telgram.bot.core.component.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import sa.telgram.bot.core.component.message.Message;
import sa.telgram.bot.core.component.RoleManager;

import java.util.*;

@RequiredArgsConstructor
public class RoleManagerImp implements RoleManager {
    Map<String, Set<String>> roles = new HashMap();

    @Value("${bot.roles.default}")
    private String DEFAULT_ROLE;

    private Set<String> defaultSet(String key) {
        return new HashSet<>(List.of(DEFAULT_ROLE));
    }

    @Override
    public Set<String> getRoles(String key) {
        return roles.computeIfAbsent(key, this::defaultSet);
    }

    @Override
    public void addRole(String key, String role) {
        getRoles(key).add(role);
    }

    @Override
    public void addRoles(String key, List<String> roles) {
        getRoles(key).addAll(roles);
    }

    @Override
    public void removeRole(String key, String role) {
        getRoles(key).remove(role);
    }

    @Override
    public void removeRoles(String key, List<String> roles) {
        getRoles(key).removeAll(roles);
    }

    @Override
    public boolean hasRole(String key, String role) {
        return getRoles(key).contains(role);
    }

    @Override
    public void update(Message message) {
        roles.put(message.getRoleKey(), message.getRoles());
    }
}