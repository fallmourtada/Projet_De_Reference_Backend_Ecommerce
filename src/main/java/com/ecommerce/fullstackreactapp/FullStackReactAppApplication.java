package com.ecommerce.fullstackreactapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

@SpringBootApplication
public class FullStackReactAppApplication {
    PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

    public static void main(String[] args) {
        SpringApplication.run(FullStackReactAppApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(JdbcUserDetailsManager jdbcUserDetailsManager)
    {
        return args ->{
            UserDetails u1=jdbcUserDetailsManager.loadUserByUsername("admin@gmail.com");
            if(u1==null)
                jdbcUserDetailsManager.createUser(
                        User.withUsername("admin@gmail.com").password(passwordEncoder().encode("1234")).roles("ADMIN").build()
                );
//
//			UserDetails u2=jdbcUserDetailsManager.loadUserByUsername("user2");
//			if(u2==null)
//				jdbcUserDetailsManager.createUser(
//						User.withUsername("user2").password(passwordEncoder().encode("123")).roles("USER").build()
//				);
        };
    }

}
