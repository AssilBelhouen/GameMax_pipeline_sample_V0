package com.gamax.gamesservice.Repository;

import com.gamax.gamesservice.Entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GameRepository extends JpaRepository<Game,Long> {
    @Query("SELECT g FROM Game g WHERE " +
            "(:title IS NULL OR LOWER(g.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
            "(:genre IS NULL OR LOWER(g.genre) LIKE LOWER(CONCAT('%', :genre, '%'))) AND " +
            "(:publisher IS NULL OR LOWER(g.publisher) LIKE LOWER(CONCAT('%', :publisher, '%')))")
    List<Game> findByCriteria(
            @Param("title") String title,
            @Param("genre") String genre,
            @Param("publisher") String publisher);
}