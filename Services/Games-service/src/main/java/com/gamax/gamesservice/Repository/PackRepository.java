package com.gamax.gamesservice.Repository;

import com.gamax.gamesservice.Entity.Pack;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PackRepository extends JpaRepository<Pack,Long> {
}
