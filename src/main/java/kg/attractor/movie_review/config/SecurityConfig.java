package kg.attractor.movie_review.config;

import kg.attractor.movie_review.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserService userService) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, UserService userService) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/web/auth/**",
                                "/auth/**",
                                "/css/**",
                                "/js/**",
                                "/images/**"
                        ).permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/vacancies/").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.PUT, "/api/vacancies/").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.DELETE, "/api/vacancies/").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.GET, "/api/resumes").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.POST, "/api/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.PUT, "/api/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.DELETE, "/api/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.DELETE, "/api/users/").fullyAuthenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/users/").fullyAuthenticated()
                        .requestMatchers("/web/profile/**").fullyAuthenticated()
                        .requestMatchers("images/").fullyAuthenticated()
                        .requestMatchers("/web/resumes").fullyAuthenticated()
                        .requestMatchers(HttpMethod.PUT, "/web/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.DELETE, "/web/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.POST, "/web/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers("/web/vacancies").fullyAuthenticated()
                        .requestMatchers(HttpMethod.PUT, "/web/vacancies").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.DELETE, "/web/vacancies").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.POST, "/web/vacancies/").hasAuthority("EMPLOYER")
                        .requestMatchers("/web/applications/**").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.POST, "/web/applications/**").hasAuthority("APPLICANT")
                        .anyRequest().permitAll())
                .formLogin(form -> form
                        .loginPage("/web/auth/login")
                        .loginProcessingUrl("/auth/login")
                        .defaultSuccessUrl("/web/user/profile")
                        .failureUrl("/web/auth/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/auth/logout"))
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                        .invalidSessionUrl("/web/auth/login")
                )
                .authenticationProvider(authenticationProvider(userService))
                .rememberMe(remember -> remember
                        .key("uniqueAndSecretKey")
                        .tokenValiditySeconds(86400)
                );

        return http.build();
    }
}