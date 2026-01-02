package com.sri.messageservice.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    @GetMapping("/message")
    public String getMessage(@AuthenticationPrincipal Jwt jwt) {
        // Now 'jwt' is the actual verified token object!
        return String.format("Hello %s! You are accessing this with scope: %s", 
            jwt.getSubject(),               // Usually 'user' or 'my-client'
            jwt.getClaim("scope"));         // Usually [message.read]
    }
}