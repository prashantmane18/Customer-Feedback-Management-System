package com.feedback.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig 
{
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth -> auth
		        .requestMatchers("/register","/login","/save").permitAll()
		        .requestMatchers("/user/**").hasRole("USER")
		        .requestMatchers("/admin/**").hasRole("ADMIN")
		        .anyRequest().authenticated()
		)
		
		.formLogin(form -> form
				.loginPage("/login")
				.permitAll()
				.successHandler((request, response,authentication) -> {
					String role = authentication.getAuthorities()
							.iterator()
							.next()
							.getAuthority();
					if(role.equals("ROLE_ADMIN"))
					{
						response.sendRedirect("/admin/dashboard");
					}
					else if(role.equals("ROLE_USER"))
					{
						response.sendRedirect("/user/dashboard");
					}
					else
					{
						response.sendRedirect("/login?error");
					}
				})
				)
			
				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/login?logout")
						);
		
		return http.build();
	}
}
