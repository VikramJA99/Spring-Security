package Spring.boot.Version.Security.Spring.boot.Version.Security.config;

import Spring.boot.Version.Security.Spring.boot.Version.Security.security.JwtFilter;
import Spring.boot.Version.Security.Spring.boot.Version.Security.sevice.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth ->
                auth
                        .requestMatchers("/auth/**").permitAll()
//                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/v1/user/**").permitAll()
//                        .hasAnyRole("USER","ADMIN")
                        .requestMatchers(HttpMethod.POST,"/api/v1/user").permitAll()
//                        .hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,"/api/v1/user/*").permitAll()
//                        .requestMatchers(HttpMethod.GET,"/api/v1/user/**").hasAnyRole("USER","ADMIN")
//                        .requestMatchers(HttpMethod.POST,"/api/v1/user").hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.PUT,"/api/v1/user/*").hasRole("ADMIN")
                        .requestMatchers("/api/v1/user").authenticated()
                        .anyRequest().authenticated())
//                .formLogin(form -> form.permitAll().defaultSuccessUrl("/home"))
//                .csrf(csrf -> {
//                    try {
//                        csrf.disable()
//                                .sessionManagement(seess -> seess.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//                    } catch (Exception e) {
//                        throw new RuntimeException(e);
//                    }
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sess ->
                        sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


    @Bean
    public UserDetailsService userDetailsService(){
        //PasswordEncoder
//        UserDetails user = User.withUsername("vikram")
//                .password(passwordEncoder().encode("1234"))
//                .roles("USER")
//                .build();
//
//        UserDetails admin = User.withUsername("Imran")
//                .password(passwordEncoder().encode("2345"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(user,admin);

//        return new CustomUserDetailsService();
        return customUserDetailsService;
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authProvider =new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    @Bean
    public PasswordEncoder passwordEncoder (){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(){
        return new ProviderManager(List.of(authenticationProvider()));
    }


}
