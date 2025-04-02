package com.gamax.gamesservice.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gamax.gamesservice.Entity.Game;
import com.gamax.gamesservice.Entity.Review;
import com.gamax.gamesservice.Service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private GameService gameService;
    @PostMapping
    public ResponseEntity<Game>addGame(@RequestBody String request){
        Game game=null;
        try {//TODO: Upload image de profile fi addGame
            game = objectMapper.readValue(request,Game.class);
            game=gameService.addGame(game);
        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialize JSON payload: " + e.getMessage(), e);
        }
        return ResponseEntity.ok().body(
                game
        );
    }
    @GetMapping
    public ResponseEntity<List<Game>>getAllGames(){
        return ResponseEntity.ok().body(
                gameService.getAllGames()
        );
    }
    @GetMapping("{id}")
    public ResponseEntity<Game>getGame(@PathVariable Long id){
        return ResponseEntity.ok().body(
                gameService.getGameById(id)
        );
    }
    @GetMapping("/search")
    public ResponseEntity<List<Game>> searchGames(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String publisher) {
        List<Game> games = gameService.searchGames(title, genre, publisher);
        return ResponseEntity.ok(games);
    }
    @GetMapping("{id}/reviews")
    //TODO: Get All Reviews Per Game
    public ResponseEntity<List<Review>>getAllReviewPerGame(@RequestBody String request){
        return ResponseEntity.ok().body(
                new ArrayList<>(Arrays.asList(new Review(),new Review()))
        );
    }
    @PutMapping("{id}")
    //TODO: Update Game
    public ResponseEntity<Game>updateGame(@PathVariable long id){
        return ResponseEntity.ok().body(
                Game.builder().build()
        );
    }
    @DeleteMapping("{id}")
    //TODO: Remove Game
    public ResponseEntity<Boolean>removeGame(@PathVariable long id){
        return ResponseEntity.ok().body(
             true
        );
    }
}
