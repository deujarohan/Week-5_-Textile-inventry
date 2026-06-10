package com.textile.security;

import com.textile.domain.Role;
import com.textile.domain.User;
import com.textile.repository.RoleRepository;
import com.textile.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class BootstrapAdmin implements ApplicationRunner {
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;
    @Value("${app.bootstrap.admin-email}") private String email;
    @Value("${app.bootstrap.admin-password}") private String password;

    @Override @Transactional
    public void run(ApplicationArguments args) {
        Role admin = roles.findByName(Role.Name.ADMIN.name()).orElseThrow();
        users.findByEmailIgnoreCase(email).orElseGet(() -> {
            User user = new User(); user.setEmail(email); user.setPasswordHash(encoder.encode(password));
            user.setRoles(Set.of(admin)); return users.save(user);
        });
    }
}
