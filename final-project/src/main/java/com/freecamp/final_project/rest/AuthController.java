package com.freecamp.final_project.rest;

import com.freecamp.final_project.dto.AuthRequestDTO;
import com.freecamp.final_project.services.AuthService;
import com.freecamp.final_project.utils.exceptions.AuthException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientProperties;
import org.springframework.http.*;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class AuthController {

    @Value("${spring.security.oauth2.client.registration.github.client-id}")
    private String clientId;

    @Value("${spring.security.oauth2.client.registration.github.client-secret}")
    private String clientSecret;

    @Value("${spring.security.oauth2.client.registration.github.redirect-uri}")
    private String redirectUri;

    private final AuthService _authService;

    public AuthController(AuthService authService) {
        this._authService = authService;
    }

    @PostMapping("/api/v1/login/")
    public ResponseEntity<?> login(@RequestBody AuthRequestDTO request) throws Exception {
        try {
            return ResponseEntity.ok(_authService.login(request));
        } catch(Exception e) {
           return ResponseEntity.internalServerError().body("Error while trying to login: " + e.getMessage());
        }

    }

    @GetMapping("/api/v1/auth/login/oauth2/code/github")
    public ResponseEntity<?> registerByGitHub(@RequestParam String code) {
        RestTemplate restTemplate = new RestTemplate();

        // Asegúrate de que el FormHttpMessageConverter esté registrado
        restTemplate.getMessageConverters().add(new FormHttpMessageConverter());
        restTemplate.getMessageConverters().add(new StringHttpMessageConverter());

        // Configura los datos del formulario
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", clientId);
        map.add("client_secret", clientSecret);
        map.add("code", code);
        map.add("redirect_uri", redirectUri);
        map.add("grant_type", "authorization_code");

        // Configura el encabezado de la solicitud
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        // Crea la entidad de la solicitud
        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(map, headers);

        // Realiza la solicitud
        ResponseEntity<String> response = restTemplate.exchange(
                "https://github.com/login/oauth/access_token",
                HttpMethod.POST,
                request,
                String.class
        );

        // Procesa la respuesta (puedes ajustar esto según tus necesidades)
        if (response.getStatusCode() == HttpStatus.OK) {
            return ResponseEntity.ok(response.getBody());
        } else {
            return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
        }
    }



}
