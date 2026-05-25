package com.kheng.movie.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LoginResponseDTO {
    private String jwtToken;
    private String username;
    private List<String> roles;
}
