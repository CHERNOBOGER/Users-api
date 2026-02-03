package com.example.usersapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

@Schema(description = "Запрос на создание/обновление пользователя")
public class UserRequest {

    @NotBlank
    @Schema(description = "Имя пользователя", example = "Пётр Петров", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotBlank
    @Email
    @Schema(description = "Email пользователя", example = "petr@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @Schema(description = "Профиль пользователя")
    private ProfileRequest profile;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public ProfileRequest getProfile() { return profile; }
    public void setProfile(ProfileRequest profile) { this.profile = profile; }

    @Schema(description = "Данные профиля (вложенная схема запроса)")
    public static class ProfileRequest {
        @Schema(description = "Возраст", example = "30")
        private Integer age;

        @Schema(description = "Город", example = "Munich")
        private String city;

        public Integer getAge() { return age; }
        public void setAge(Integer age) { this.age = age; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
    }
}
