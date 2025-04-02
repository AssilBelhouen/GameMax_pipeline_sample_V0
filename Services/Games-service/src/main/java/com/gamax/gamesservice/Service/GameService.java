package com.gamax.gamesservice.Service;

import com.gamax.gamesservice.Entity.Game;
import com.gamax.gamesservice.Repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class GameService {
    @Autowired
    private GameRepository gameRepository;

    public Game addGame(Game game) {
        if (game == null)
            throw new IllegalArgumentException("game is null");
        game.setId(null);
        game.setRating(0);
        //tnajem tzid ajout mta3 il reviews fard tharba
        game.setReviews(new ArrayList<>());

        return gameRepository.save(game);
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll()
                /* optional
                .stream()
                .map(game -> Game.builder()
                        .title(game.getTitle())
                        .description(game.getDescription())
                        .rating(game.getRating())
                        .build()
                )
                .collect(Collectors.toList());

                 //*/
                ;
    }

    public Game getGameById(Long id) {
        return gameRepository.findById(id).orElseThrow(() -> new RuntimeException("Game not Found"));
    }
    public List<Game> searchGames(String title, String genre,  String publisher) {
        return gameRepository.findByCriteria(title, genre, publisher);
    }

}