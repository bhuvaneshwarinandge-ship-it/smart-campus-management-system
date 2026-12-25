package com.techmasters.student.Mgntsys.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration
@EnableMethodSecurity(prePostEnabled = true) // <--- Placed here
public class MethodSecurityConfig {
    // configuration details
}