package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Đã loại bỏ accountService vì Spring Security tự động tìm bean UserDetailsService trong context

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                // Static resources & root
                .requestMatchers("/", "/images/**", "/css/**", "/js/**").permitAll()
                // Chỉ ADMIN mới được tạo/sửa/xóa sản phẩm
                .requestMatchers("/products/create", "/products/edit/**", "/products/edit",
                        "/products/delete/**").hasAuthority("ROLE_ADMIN")
                // Mọi user đã đăng nhập đều vào được /products và /cart
                .anyRequest().authenticated()
        )
        .formLogin(form -> form.defaultSuccessUrl("/products", true))
        .logout(withDefaults());

        return http.build();
    }
}
