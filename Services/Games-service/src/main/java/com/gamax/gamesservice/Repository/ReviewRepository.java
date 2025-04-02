package com.gamax.gamesservice.Repository;

import com.gamax.gamesservice.Entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review,Long> {
}
