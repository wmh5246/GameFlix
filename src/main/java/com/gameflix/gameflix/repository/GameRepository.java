package com.gameflix.gameflix.repository;

import com.gameflix.gameflix.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}
