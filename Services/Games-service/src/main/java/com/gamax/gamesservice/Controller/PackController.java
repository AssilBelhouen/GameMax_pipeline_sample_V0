package com.gamax.gamesservice.Controller;

import com.gamax.gamesservice.Entity.Game;
import com.gamax.gamesservice.Entity.Pack;
import com.gamax.gamesservice.Entity.Review;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/packs")
public class PackController {
    @PostMapping
    //TODO: Create Pack
    public ResponseEntity<Pack>CreatePack(){
        return ResponseEntity.ok().body(Pack.builder().build());
    }
    @GetMapping
    //TODO: Get All Packs
    public  ResponseEntity<List<Pack>>GetAllPacks(){
        return ResponseEntity.ok().body(
                new ArrayList<>(Arrays.asList(new Pack(),new Pack()))
        );
    }
    @GetMapping("{id}")
    //TODO: Get pack
    public ResponseEntity<Pack>GetPack(@PathVariable long id){
        return ResponseEntity.ok().body(new Pack());
    }
    @GetMapping("{id}/games")
    //TODO: Get All games per pack
    public  ResponseEntity<List<Game>>GetGamesListPerPack(@PathVariable long id){
        return ResponseEntity.ok().body(
                new ArrayList<>(Arrays.asList(new Game(),new Game()))
        );
    }
    @GetMapping("available")
    public ResponseEntity<List<Pack>>GetavailablePacks(){
        return ResponseEntity.ok().body(
                new ArrayList<>(Arrays.asList(new Pack(),new Pack()))
        );
    }
    @PutMapping("{id}")
    //TODO: UPDATE Pack
    public ResponseEntity<Pack>UpdatePack(@PathVariable long id, @RequestBody String request){
        return ResponseEntity.ok().body(
                new Pack()
        );
    }
}
