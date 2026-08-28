package com.auction.platform.dto;

import com.auction.platform.model.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class AuthDTOs {

    public static class RegisterRequest {
        @NotBlank(message = "Email is required")
        @Email(message = "Must be a valid email address")
        private String email;

        @NotBlank(message = "Password is required")
        private String password;

        @NotBlank(message = "Name is required")
        private String name;

        private String phone;

        @NotNull(message = "Role is required")
        private Role role;

        public RegisterRequest() {}

        public RegisterRequest(String email, String password, String name, String phone, Role role) {
            this.email = email;
            this.password = password;
            this.name = name;
            this.phone = phone;
            this.role = role;
        }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public Role getRole() { return role; }
        public void setRole(Role role) { this.role = role; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String email;
            private String password;
            private String name;
            private String phone;
            private Role role;

            public Builder email(String email) { this.email = email; return this; }
            public Builder password(String password) { this.password = password; return this; }
            public Builder name(String name) { this.name = name; return this; }
            public Builder phone(String phone) { this.phone = phone; return this; }
            public Builder role(Role role) { this.role = role; return this; }

            public RegisterRequest build() {
                return new RegisterRequest(email, password, name, phone, role);
            }
        }
    }

    public static class LoginRequest {
        @NotBlank(message = "Email is required")
        @Email
        private String email;

        @NotBlank(message = "Password is required")
        private String password;

        public LoginRequest() {}

        public LoginRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String email;
            private String password;

            public Builder email(String email) { this.email = email; return this; }
            public Builder password(String password) { this.password = password; return this; }

            public LoginRequest build() {
                return new LoginRequest(email, password);
            }
        }
    }

    public static class JwtAuthResponse {
        private String accessToken;
        private String tokenType = "Bearer";
        private UUID userId;
        private String email;
        private String name;
        private Role role;
        private String kycStatus;

        public JwtAuthResponse() {}

        public JwtAuthResponse(String accessToken, String tokenType, UUID userId, String email, String name, Role role, String kycStatus) {
            this.accessToken = accessToken;
            if (tokenType != null) this.tokenType = tokenType;
            this.userId = userId;
            this.email = email;
            this.name = name;
            this.role = role;
            this.kycStatus = kycStatus;
        }

        public String getAccessToken() { return accessToken; }
        public void setAccessToken(String accessToken) { this.accessToken = accessToken; }

        public String getTokenType() { return tokenType; }
        public void setTokenType(String tokenType) { this.tokenType = tokenType; }

        public UUID getUserId() { return userId; }
        public void setUserId(UUID userId) { this.userId = userId; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Role getRole() { return role; }
        public void setRole(Role role) { this.role = role; }

        public String getKycStatus() { return kycStatus; }
        public void setKycStatus(String kycStatus) { this.kycStatus = kycStatus; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String accessToken;
            private String tokenType = "Bearer";
            private UUID userId;
            private String email;
            private String name;
            private Role role;
            private String kycStatus;

            public Builder accessToken(String accessToken) { this.accessToken = accessToken; return this; }
            public Builder tokenType(String tokenType) { this.tokenType = tokenType; return this; }
            public Builder userId(UUID userId) { this.userId = userId; return this; }
            public Builder email(String email) { this.email = email; return this; }
            public Builder name(String name) { this.name = name; return this; }
            public Builder role(Role role) { this.role = role; return this; }
            public Builder kycStatus(String kycStatus) { this.kycStatus = kycStatus; return this; }

            public JwtAuthResponse build() {
                return new JwtAuthResponse(accessToken, tokenType, userId, email, name, role, kycStatus);
            }
        }
    }
}
