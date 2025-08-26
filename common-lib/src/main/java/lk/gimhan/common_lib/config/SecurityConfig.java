package lk.gimhan.common_lib.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration; // New import
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    // No longer need to manually configure AuthenticationManagerBuilder here
    // Spring Security will automatically pick up UserDetailsService and PasswordEncoder beans

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // Modern way to disable CSRF
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth // Use authorizeHttpRequests
                        .requestMatchers(
                                "/api/users/register",
                                "/api/users/login",
                                "/api/users/confirm"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }


//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        return http
//                .csrf(csrf -> csrf.disable()) // Modern way to disable CSRF
//                .cors(Customizer.withDefaults())
//                .authorizeHttpRequests(auth -> auth // Use authorizeHttpRequests
//                        .requestMatchers(
//                                "/api/users/register",
//                                "/api/users/login",
//                                "/api/users/confirm"
//                        ).permitAll()
//                        .requestMatchers("/files/**").permitAll()
//                        .requestMatchers("/api/claim/submit-with-file").hasRole("CUSTOMER")
//                        .requestMatchers("/api/claim/my-claims").hasRole("CUSTOMER")
//                        .requestMatchers("/api/claim/pending", "/api/claim/**/approve", "/api/claim/**/reject").hasRole("ADMIN")
//                        .anyRequest().authenticated()
//                )
//                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
//                .build();
//    }

    /**
     * Exposes the AuthenticationManager as a Bean.
     * In Spring Security 6+, the AuthenticationManager is typically obtained from
     * AuthenticationConfiguration. Spring will automatically wire in the
     * UserDetailsService and PasswordEncoder beans that are defined in this configuration.
     *
     * @param authenticationConfiguration The AuthenticationConfiguration provided by Spring.
     * @return An AuthenticationManager instance.
     * @throws Exception if an error occurs while getting the AuthenticationManager.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * Defines the PasswordEncoder bean for encoding and verifying passwords.
     *
     * @return A BCryptPasswordEncoder instance.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
