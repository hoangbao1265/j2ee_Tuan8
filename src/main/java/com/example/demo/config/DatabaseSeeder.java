package com.example.demo.config;

import com.example.demo.model.Account;
import com.example.demo.model.Role;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Tạo Role nếu chưa có
        Role adminRole = roleRepository.findByName("ROLE_ADMIN");
        if (adminRole == null) {
            adminRole = new Role();
            adminRole.setName("ROLE_ADMIN");
            adminRole = roleRepository.save(adminRole);
            System.out.println("[Seeder] Đã tạo ROLE_ADMIN");
        }

        Role userRole = roleRepository.findByName("ROLE_USER");
        if (userRole == null) {
            userRole = new Role();
            userRole.setName("ROLE_USER");
            userRole = roleRepository.save(userRole);
            System.out.println("[Seeder] Đã tạo ROLE_USER");
        }

        // Tạo/cập nhật Account admin
        Account admin = accountRepository.findByLoginName("admin").orElse(new Account());
        admin.setLogin_name("admin");
        admin.setPassword(passwordEncoder.encode("123456"));
        Set<Role> adminRoles = new HashSet<>();
        adminRoles.add(adminRole);
        admin.setRoles(adminRoles);
        accountRepository.save(admin);
        System.out.println("[Seeder] Admin account OK - username: admin, password: 123456");

        // Tạo/cập nhật Account user1
        Account user = accountRepository.findByLoginName("user1").orElse(new Account());
        user.setLogin_name("user1");
        user.setPassword(passwordEncoder.encode("123456"));
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(userRole);
        user.setRoles(userRoles);
        accountRepository.save(user);
        System.out.println("[Seeder] User account OK - username: user1, password: 123456");
    }
}
