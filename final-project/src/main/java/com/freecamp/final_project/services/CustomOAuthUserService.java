package com.freecamp.final_project.services;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2UserAuthority;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

@Service
public class CustomOAuthUserService extends DefaultOAuth2UserService {

    private  final AuthService _authService;

    public CustomOAuthUserService(AuthService authService) {
        this._authService = authService;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        Map<String, Object> attributes = oAuth2User.getAttributes();

        String username = (String) attributes.get("login");
        String email = (String) attributes.get("email");
        Set<String> roles = Collections.singleton("ROLE_USER");

        // RRegister or update the user

        return new DefaultOAuth2User(
                Collections.singleton(new OAuth2UserAuthority(attributes)),
                attributes,
                "login"
        );
    }





}
