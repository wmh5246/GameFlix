package com.gameflix.gameflix.repository;

import com.gameflix.gameflix.model.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUserUsername(String username);
    boolean existsByUserUsernameAndGameId(String username, Long gameId);
    Optional<Favorite> findByUserUsernameAndGameId(String username, Long gameId);
}
