package com.smartcontacts.smartcontacts.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
// import org.springframework.security.config.Customizer;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
// import org.springframework.security.web.authentication.AuthenticationFailureHandler;
// import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.smartcontacts.smartcontacts.controllers.services.Impl.SecurityCustomUserDetailService;


@Configuration
public class SecurityConfig {

    @Autowired
    private SecurityCustomUserDetailService userDetailService;

    @Autowired
    private OAuthAuthenticationSuccessHandler handler;

    // 🔐 Authentication Provider (DB login)
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // 🔐 Security Configuration
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/user/**").authenticated()
                        .anyRequest().permitAll())

                .formLogin(formLogin -> {

                    formLogin.loginPage("/login");
                    formLogin.loginProcessingUrl("/authenticate");
                    formLogin.successForwardUrl("/user/dashboard");
                    formLogin.failureForwardUrl("/login?error=true");

                    formLogin.usernameParameter("email");
                    formLogin.passwordParameter("password");
                    // formLogin.failureHandler(new AuthenticationFailureHandler() {

                    //     @Override
                    //     public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
                    //             AuthenticationException exception) throws IOException, ServletException {
                    //         // TODO Auto-generated method stub
                    //         throw new UnsupportedOperationException("Unimplemented method 'onAuthenticationFailure'");
                    //     }
                        
                    // });

                    // formLogin.successHandler(new AuthenticationSuccessHandler() {
                        
                    // });
                })

                .logout(logout -> logout
                        .logoutUrl("/do-logout")
                        .logoutSuccessUrl("/login?logout=true"))

                .csrf(AbstractHttpConfigurer::disable);

                // Oauth2 configure

                http.oauth2Login(oauth -> {
                    oauth.loginPage("/login");
                    oauth.successHandler(handler);
                });

        return http.build();
    }

    // 🔐 Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}