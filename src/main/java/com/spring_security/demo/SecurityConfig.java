package com.spring_security.demo;

import jakarta.servlet.DispatcherType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

//    @Bean
//    SecurityFilterChain filterChain(HttpSecurity http) {
//        return http
//                .authorizeHttpRequests(
//                        auth -> auth
//
//                                // Let internal error dispatches through, so we see the real status code
//                                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
////                                .requestMatchers("/api/payroll/**").authenticated()
////                                .requestMatchers("/api/**").permitAll()
//                                // Everything else requires a logged-in user
//                                .anyRequest().authenticated()
//
//                        )
//                .formLogin(Customizer.withDefaults())
//                .httpBasic(Customizer.withDefaults())
//                .build();
//    }


    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) {
        return http

                .csrf(AbstractHttpConfigurer::disable) // TODO Module 6: re-enable CSRF

                .authorizeHttpRequests(
                    auth -> auth
                            .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

//                            .requestMatchers(HttpMethod.POST, "/api/menu").authenticated()
//                            .requestMatchers("/api/orders").authenticated()

                            .requestMatchers(HttpMethod.GET, "/api/menu", "/api/menu/*").permitAll()
                            .requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()

                            .anyRequest().authenticated()

                )
                .formLogin(
                        //Customizer.withDefaults()
                        formLogin -> formLogin
                                .defaultSuccessUrl("/api/orders", false) // false = prefer the saved request
                                .failureUrl("/login?error")
                                .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .httpBasic(Customizer.withDefaults())

                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        //return new BCryptPasswordEncoder(12);
        return new BCryptPasswordEncoder(); // 10 x default
    }

    // LO COMENTAMOS PORQUE YA CREAMOS NUESTRA PROPIA CLASE DbUserDetailsService QUE EXTIENDE DE UserDetailsService
//    @Bean
//    UserDetailsService userDetailsService(PasswordEncoder encoder) {
//        UserDetails erick = User
//                .withUsername("erick")
//                .password(encoder.encode("cheesecake123"))
//                .roles("USER")
//                .build();
//
//        UserDetails armando = User
//                .withUsername("armando")
//                .password(encoder.encode("1234"))
//                .roles("USER")
//                .build();
//
//        return new InMemoryUserDetailsManager(erick, armando);
//    }

//    @Bean
//    CommandLineRunner printHashes(PasswordEncoder encoder) {
//        return args -> {
//            String h1 = encoder.encode("cheesecake123");
//            String h2 = encoder.encode("cheesecake123");
//            System.out.println("h1 = " + h1);
//            System.out.println("h2 = " + h2);
//            System.out.println("equal? " + h1.equals(h2));
//            System.out.println("matches h1? " + encoder.matches("cheesecake123", h1));
//            System.out.println("matches h2? " + encoder.matches("cheesecake123", h2));
//        };
//    }

}
