package com.poly.location.security.config;

import com.poly.location.security.entities.AppRole;
import com.poly.location.security.entities.AppUser;
import com.poly.location.security.repositories.RoleRepository;
import com.poly.location.security.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;

import java.util.List;
import java.util.UUID;

@Configuration
@AllArgsConstructor
public class BeanConfig {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    // 1) UserDetailsService : charge AppUser → UserDetails
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            AppUser appUser = userRepository.findByUsername(username);
            if (appUser == null) {
                throw new UsernameNotFoundException("Utilisateur non trouvé");
            }
            return new User(
                    appUser.getUsername(),
                    appUser.getPassword(),
                    appUser.getRoles()
                            .stream()
                            .map(role -> new org.springframework.security.core.authority.SimpleGrantedAuthority(role.getNom()))
                            .toList()
            );
        };
    }

    // 2) PasswordEncoder (BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 3) AuthenticationProvider
    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,
                                                            PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }

    // 4) AuthenticationManager (utilisé dans AuthController)
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // 5) Initialisation des rôles et users
    @Bean
    public CommandLineRunner initUsers(PasswordEncoder passwordEncoder) {
        return args -> {
            if (roleRepository.count() == 0) {
                roleRepository.save(AppRole.builder().nom("USER").build());
                roleRepository.save(AppRole.builder().nom("ADMIN").build());
            }

            AppRole roleUser = roleRepository.findById("USER").get();
            AppRole roleAdmin = roleRepository.findById("ADMIN").get();

            if (userRepository.count() == 0) {
                userRepository.save(AppUser.builder()
                        .id(UUID.randomUUID().toString())
                        .username("user")
                        .password(passwordEncoder.encode("1234"))
                        .email("user@example.com")
                        .roles(List.of(roleUser))
                        .build());

                userRepository.save(AppUser.builder()
                        .id(UUID.randomUUID().toString())
                        .username("admin")
                        .password(passwordEncoder.encode("1234"))
                        .email("admin@example.com")
                        .roles(List.of(roleUser, roleAdmin))
                        .build());
            }
        };
    }
}
