package sa.telegram.bot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sa.telegram.bot.core.component.RoleManager;
import sa.telegram.bot.model.Role;
import sa.telegram.bot.repository.RoleRepository;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RoleService implements RoleManager {
    private final RoleRepository roleRepository;

    @Override
    @Transactional(readOnly = true)
    public Set<String> getRoles(String key) {
        return roleRepository.findByKey(key)
                             .map(Role::getRoles)
                             .orElse(Collections.emptySet());
    }

    @Override
    @Transactional
    public void addRole(String key, String role) {
        Role roleEntity = getOrCreateRole(key);
        roleEntity.getRoles().add(role);
        roleRepository.save(roleEntity);
    }

    @Override
    @Transactional
    public void addRoles(String key, List<String> roles) {
        if (roles == null || roles.isEmpty()) return;

        Role roleEntity = getOrCreateRole(key);
        roleEntity.getRoles().addAll(roles);
        roleRepository.save(roleEntity);
    }

    @Override
    @Transactional
    public void removeRole(String key, String role) {
        roleRepository.findByKey(key).ifPresent(roleEntity -> {
            if (roleEntity.getRoles().remove(role)) {
                roleRepository.save(roleEntity);
            }
        });
    }

    @Override
    @Transactional
    public void removeRoles(String key, List<String> roles) {
        if (roles == null || roles.isEmpty()) return;

        roleRepository.findByKey(key).ifPresent(roleEntity -> {
            if (roleEntity.getRoles().removeAll(roles)) {
                roleRepository.save(roleEntity);
            }
        });
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasRole(String key, String role) {
        return roleRepository.findByKey(key)
                             .map(roleEntity -> roleEntity.getRoles().contains(role))
                             .orElse(false);
    }

    @Transactional(readOnly = true)
    public List<String> getKeysContainingRole(String value) {
        if (value == null) return Collections.emptyList();
        return roleRepository.findByRoles(value)
                             .stream()
                             .map(Role::getKey)
                             .toList();
    }

    @Transactional(readOnly = true)
    public boolean roleExists(String role) {
        if (role == null) return false;
        return roleRepository.existsByRoles(role);
    }

    @Transactional
    public boolean setRoleIfNotExist(String key, String role) {
        if (roleExists(role)) return false;
        addRole(key, role);
        return true;
    }

    private Role getOrCreateRole(String key) {
        return roleRepository.findByKey(key)
                             .orElse(Role.builder()
                                         .key(key)
                                         .roles(new HashSet<>())
                                         .build());
    }
}
