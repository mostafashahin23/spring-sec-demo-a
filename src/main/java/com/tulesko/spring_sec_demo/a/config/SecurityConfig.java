package com.tulesko.spring_sec_demo.a.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    //Customizer<CsrfConfigurer<HttpSecurity>> custCsrf =new   Customizer<CsrfConfigurer<HttpSecurity>>(){

      //  @Override
       // public void customize(CsrfConfigurer<HttpSecurity> configurer) {
           // configurer.disable();
       // }
  //  };
  //  http.csrf(custCsrf);
   // Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> custhttp =new  Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry>(){
//        @Override
      //  public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry) {
     //       authorizationManagerRequestMatcherRegistry.anyRequest().authenticated();
    //    }
   // };

          //  http.authorizeHttpRequests(custhttp);
//////////////////////////////////////////////////
//    http
//            .csrf(customizer ->customizer.disable())
//    .authorizeHttpRequests(request -> request
//                    .requestMatchers("register")
//            .permitAll()
//            .anyRequest().authenticated())
//     .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//
//
    ////////////////////////////////////////////////
    http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("register","login") // <-- must include slash
                    .permitAll()
                    .anyRequest().authenticated()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


    return http.build();

}
  //  @Bean
  //  public UserDetailsService UserDetailsService(){
     //   UserDetails user = User
            //    .withDefaultPasswordEncoder()
            //    .username("mostafa")
           //     .password("n@123")
           //     .roles("USER")
           //     .build();
    //    UserDetails admin = User
            //    .withDefaultPasswordEncoder()
           //     .username("admin")
           //     .password("admin@78")
            //    .roles("ADMIN")
            //    .build();

  //  return new InMemoryUserDetailsManager(user,admin);
  //  }
    @Autowired
    private UserDetailsService userDetailsService;
     @Autowired
    private JwtFilter jwtFilter ;
    @Bean
    public AuthenticationProvider authProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return provider;

    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();

    }

}
