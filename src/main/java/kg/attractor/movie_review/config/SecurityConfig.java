package kg.attractor.movie_review.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import javax.sql.DataSource;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
public class SecurityConfig {
    private final DataSource dataSource;

    @Bean
    public PasswordEncoder passwordEncoder() {
        System.out.println(new BCryptPasswordEncoder().encode("password"));
        return new BCryptPasswordEncoder();
    }

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        String fetchUser = "select email, password, enabled " +
                "from users " +
                "where email = ?";
        String fetchRoles = "select u.email, r.role\n" +
                "from users u\n" +
                "join roles r on u.role_id = r.id\n" +
                "where u.email = ?";

        auth.jdbcAuthentication()
                .dataSource(dataSource)
                .usersByUsernameQuery(fetchUser)
                .authoritiesByUsernameQuery(fetchRoles);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.ALWAYS))
                .formLogin(login -> login
                        .loginPage("/auth/login")
                        .loginProcessingUrl("/auth/login")
                        .defaultSuccessUrl("/")
                        .failureUrl("/auth/login?error=true")
                        .permitAll())
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                        .permitAll())
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers(HttpMethod.POST, "/vacancies/").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.PUT, "/vacancies/").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.DELETE, "/vacancies/").hasAuthority("EMPLOYER")
                        .requestMatchers(HttpMethod.POST, "/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.PUT, "/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers(HttpMethod.DELETE, "/resumes/").hasAuthority("APPLICANT")
                        .requestMatchers("/web/user/").hasAnyAuthority("EMPLOYER", "APPLICANT")
                        .requestMatchers(HttpMethod.DELETE, "/users/").fullyAuthenticated()
                        .requestMatchers(HttpMethod.PUT, "/users/").fullyAuthenticated()
                        .requestMatchers("images/").fullyAuthenticated()
                        .anyRequest().permitAll());

        return http.build();
    }


}