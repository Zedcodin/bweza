package com.example.Bweza.modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue
    private Long Id;
    private String firstName;
    private String lastName;
    private String password;
    @Column(nullable = false, unique = true)
    private String email;
}
