package com.freecamp.final_project.services;

import com.freecamp.final_project.dto.AuthRequestDTO;
import com.freecamp.final_project.dto.AuthResponseDTO;
import com.freecamp.final_project.security.service.JwtAuthenticationService;
import com.freecamp.final_project.services.intefaces.IAuthService;
import com.freecamp.final_project.utils.exceptions.AuthException;
import lombok.AllArgsConstructor;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientProperties;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.Map;

@Service
@AllArgsConstructor
public class AuthService implements IAuthService {

    private AuthenticationManager _authenticationManager;

    private JwtAuthenticationService _jwtAuthenticationService;

    @Override
    public AuthResponseDTO login(AuthRequestDTO request) throws  Exception {
        try {
            Authentication authentication = _authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
            ));

            SecurityContextHolder.getContext().setAuthentication(authentication);

             String token = _jwtAuthenticationService.generateToken(authentication);

             if(token != null && _jwtAuthenticationService.validateToken(token)) {
                 return new AuthResponseDTO(
                         request.getUsername(),
                         token,
                         _jwtAuthenticationService.extractExpirationDate(token),
                         "Bearer "
                 );
             }
        } catch (Exception e) {
            throw new Exception("Error occurred " + e.getMessage());
        }
        return null;
    }

    @Override
    public Map<String, Object> loginWithGithub(OAuth2ClientProperties properties) throws AuthException {
        try {
            return Collections.singletonMap("name", properties);
        } catch(Exception e) {
            throw  new AuthException("Failed to login with Github " + e.getMessage());
        }
    }

    @Override
    public AuthResponseDTO loginWithGoogle() {
        return null;
    }

    @Override
    public String logout() throws Exception {
        return null;
    }


    // TODO: implement register method

}

