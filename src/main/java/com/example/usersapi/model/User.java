package com.example.usersapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Сущность пользователя")
public class User {

    @Schema(description = "ID пользователя", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Имя пользователя", example = "Иван Иванов", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "Email пользователя", example = "ivan@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @Schema(description = "Профиль пользователя (вложенная схема)")
    private Profile profile;

    public User() {}

    public User(Long id, String name, String email, Profile profile) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.profile = profile;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Profile getProfile() { return profile; }
    public void setProfile(Profile profile) { this.profile = profile; }

    @Schema(description = "Дополнительные данные пользователя")
    public static class Profile {
        @Schema(description = "Возраст", example = "28")
        private Integer age;

        @Schema(description = "Город", example = "Berlin")
        private String city;

        public Profile() {}

        public Profile(Integer age, String city) {
            this.age = age;
            this.city = city;
        }

        public Integer getAge() { return age; }
        public void setAge(Integer age) { this.age = age; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
    }
}
