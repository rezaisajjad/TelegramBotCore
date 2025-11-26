package sa.telgram.bot.core.model;

import sa.telgram.bot.core.component.RoleManager;
import sa.telgram.bot.core.component.StateRepository;
import sa.telgram.bot.core.component.message.Message;

import java.util.List;
import java.util.Set;

import static java.util.Objects.nonNull;

public abstract class TelegramMessageAbs implements Message {

    abstract StateRepository getStateRepository();

    abstract RoleManager getRoleManager();

    @Override
    public String getState() {
        return getStateRepository().getState(getStateKey());
    }

    @Override
    public void setState(String state) {
        getStateRepository().update(getStateKey(), state.trim());
    }

    @Override
    public boolean hasState() {
        return nonNull(getState()) && !getState().isBlank();
    }

    @Override
    public Set<String> getRoles() {
        return getRoleManager().getRoles(getRoleKey());
    }

    @Override
    public void addRole(String role) {
        getRoleManager().addRole(getRoleKey(), role.trim());
    }

    @Override
    public void addRoles(List<String> rolesList) {
        getRoleManager().addRoles(getRoleKey(), rolesList.stream().map(String::trim).toList());
    }

    @Override
    public void removeRole(String role) {
        getRoleManager().removeRole(getRoleKey(), role);
    }

    @Override
    public void removeRoles(List<String> roles) {
        getRoleManager().removeRoles(getRoleKey(), roles);
    }

    @Override
    public boolean hasRole(String role) {
        return getRoleManager().hasRole(getRoleKey(), role);
    }
}
