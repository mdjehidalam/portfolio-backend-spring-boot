package com.portfolio.portfolio.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;
    private String name ;
    private String username;
    private String header;
    private String about;
    private String email;
    private String mobileNo;
    private String password;
    @OneToOne(cascade = CascadeType.ALL)
    private Media media;
}
