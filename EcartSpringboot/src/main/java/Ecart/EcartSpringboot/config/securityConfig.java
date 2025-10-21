package Ecart.EcartSpringboot.config;

//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.web.DefaultSecurityFilterChain;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.stereotype.Controller;
//
//@Configuration
//@EnableWebSecurity
//public class securityConfig {
//	
//	@Bean
//	 public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//	        http.csrf(csrf -> csrf.disable()) 
//	            .authorizeHttpRequests(auth -> auth
//	                .requestMatchers("/api/Products/**").permitAll()
//	                
//	                .anyRequest().authenticated()            
//	            )
//	            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//	            ;
//
//	        return http.build();
//	 }
//}
