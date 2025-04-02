package com.gamax.gamesservice.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Review implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private float rate;
    private String title;
    @Column(length = 1000)
    private String description;
    @ManyToOne
    @JoinColumn(name="game_id")
    private Game game;
}
