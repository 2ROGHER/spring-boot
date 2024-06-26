package com.freecamp.final_project.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class AuthResponseDTO {
    private String username;
    private String token;
    private Date expiration;
    private String type;
}
