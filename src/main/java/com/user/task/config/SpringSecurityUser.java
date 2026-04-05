package com.user.task.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import lombok.AllArgsConstructor;

@Configuration
@AllArgsConstructor
public class SpringSecurityUser {

	private UserDetailsService userDetailsService;
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.csrf((csrf)->csrf.disable())
		.authorizeHttpRequests((authorize)->
		authorize
		.requestMatchers("/register/**","/login").permitAll()
//		.requestMatchers("/home").permitAll()
		.requestMatchers("/users").hasRole("USER")
		.anyRequest().authenticated()
		)
		.formLogin((login)->login
				.loginPage("/login")
				.loginProcessingUrl("/authenticate")
				.usernameParameter("email")
				.passwordParameter("password")
				.defaultSuccessUrl("/users",true)
				.failureUrl("/login?error=true")
				.permitAll()
		)
		.logout((logout)-> logout
				.logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
				.logoutSuccessUrl("/login?logout")
				.permitAll()
				);
		return http.build();
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	public void configureGlobal(AuthenticationManagerBuilder builder) throws Exception {
		builder.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
	}
}
