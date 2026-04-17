package com.alex.usersapi.dto;

public class UserResponseDTO {

    private Long id;
    private String prenom;
    private int age;

    public UserResponseDTO(Long id, String prenom, int age) {
        this.id = id;
        this.prenom = prenom;
        this.age = age;
    }

    public Long getId() { return id; }
    public String getPrenom() { return prenom; }
    public int getAge() { return age; }
}