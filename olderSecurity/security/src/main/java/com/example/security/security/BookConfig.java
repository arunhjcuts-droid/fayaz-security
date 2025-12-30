package com.example.security.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.authentication.configurers.userdetails.DaoAuthenticationConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.security.service.MyUserDetailsService;

@Configuration
public class BookConfig {

    private final MyUserDetailsService myUserDetailsService;

    public BookConfig(MyUserDetailsService myUserDetailsService) {
        this.myUserDetailsService = myUserDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // @Bean
    // public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
    //     return new InMemoryUserDetailsManager(
    //         User.withUsername("bharathan")
    //             .password(passwordEncoder.encode("bharathan@123"))
    //             .roles("USER")
    //             .build(),
    //         User.withUsername("Aswin")
    //             .password(passwordEncoder.encode("aswin@123"))
    //             .roles("ADMIN","USER")
    //             .build()
    //     );
    // }
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
       DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
       provider.setUserDetailsService(myUserDetailsService);
       provider.setPasswordEncoder(passwordEncoder());
       return provider;
    }

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    //     http
    //             .csrf(csrf -> csrf.disable())
    //             .authorizeHttpRequests(auth -> auth
    //             .requestMatchers(HttpMethod.GET, "/api/books/**").hasAnyRole("USER", "ADMIN")
    //             .requestMatchers("/api/books/**").hasRole("ADMIN")
    //             .anyRequest().authenticated()
    //             )
    //             .formLogin(form -> form
    //             .defaultSuccessUrl("/api/books", true))
    //             .logout(logout -> logout
    //             .logoutUrl("/logout")
    //             .logoutSuccessUrl("/login")
    //             .invalidateHttpSession(true)
    //             .deleteCookies("JSESSIONID")
    //             .permitAll()
    //             )
    //             .httpBasic(httpsBasic -> {
    //             });
    //     // .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
    //     return http.build();

    // }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/books/**")
                    .hasAnyRole("USER", "ADMIN")
                .requestMatchers("/api/books/**")
                    .hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .defaultSuccessUrl("/api/books", true)
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
            )
            .httpBasic(httpBasic->{});

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

}
