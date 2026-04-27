package com.mytests.spring.security5test;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import static org.springframework.security.config.Customizer.withDefaults;

@EnableWebSecurity
@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Bean
    public UserDetailsService users() {

        User.UserBuilder users = User.withDefaultPasswordEncoder();
        UserDetails guest = users
                .username("user")
                .password("jolt")
                .roles("USER")
                .build();
        UserDetails user = users
                .username("me")
                .password("jolt")
                .roles("VIP")
                .build();
        UserDetails admin = users
                .username("admin")
                .password("jolt")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin, guest);
    }
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .authorizeRequests()
                .antMatchers("/","/actuator").permitAll()
                .antMatchers(HttpMethod.GET, "/path1/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_VIP")
                .regexMatchers("/path2.*").hasRole("USER")
                .antMatchers("/path3").access("hasRole('ADMIN') or hasRole('USER')")
                .mvcMatchers("/path4").hasAuthority("ROLE_VIP")
                .anyRequest().authenticated()
                .and()
                .httpBasic(withDefaults());
    }
    
}
