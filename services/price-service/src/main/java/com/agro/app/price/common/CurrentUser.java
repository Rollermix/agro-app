package com.agro.app.price.common;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import java.util.UUID;

public class CurrentUser {
    private CurrentUser(){}

        public static UUID id(Jwt jwt){
            String subject = jwt.getSubject();
            if(subject == null){
                throw new InvalidBearerTokenException("Token has no subject");
            }
            return UUID.fromString(subject);
        }
    }

