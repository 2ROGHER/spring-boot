package com.freecamp.final_project.services.intefaces;

import com.freecamp.final_project.dto.AuthRequestDTO;
import com.freecamp.final_project.dto.AuthResponseDTO;
import com.freecamp.final_project.utils.exceptions.AuthException;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientProperties;

import java.util.Map;

public interface IAuthService {
    AuthResponseDTO login(AuthRequestDTO request) throws  Exception;
    Map<String, Object> loginWithGithub(OAuth2ClientProperties properties) throws AuthException;
    AuthResponseDTO loginWithGoogle();
//    Customer  (Customer customer);
    String logout() throws Exception;
}
