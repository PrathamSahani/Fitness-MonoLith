package com.security.demo.controller;

import lombok.*;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    String username;
    String password;

}
