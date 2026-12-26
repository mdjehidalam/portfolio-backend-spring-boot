package com.portfolio.portfolio.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SocialMedia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 150 , nullable = false, unique = true)
    private String name;
    @Column(nullable = false)
    private String iconLink;
    @Column(nullable = false)
    private String url ;
}
