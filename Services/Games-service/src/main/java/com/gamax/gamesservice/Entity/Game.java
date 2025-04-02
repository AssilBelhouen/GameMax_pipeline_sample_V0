package com.gamax.gamesservice.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Game implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String gamePictureUrl;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String genre;
    @Column(length = 1000)
    private String description;
    private String publisher;
    private float rating;
    @OneToMany(mappedBy = "game",cascade = CascadeType.ALL)
    @Column(name = "review")
    private List<Review>Reviews;
}
