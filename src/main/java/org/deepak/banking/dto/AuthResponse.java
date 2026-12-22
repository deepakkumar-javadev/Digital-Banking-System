package org.deepak.banking.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AuthResponse {

    private String token;
    private String tokenType = "Bearer";
    private String email;

    public AuthResponse(String token, String email) {
        this.token = token;
        this.email = email;
    }

}
