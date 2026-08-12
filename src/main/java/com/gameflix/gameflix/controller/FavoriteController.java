package com.gameflix.gameflix.controller;

import com.gameflix.gameflix.model.Favorite;
import com.gameflix.gameflix.model.Game;
import com.gameflix.gameflix.model.User;
import com.gameflix.gameflix.repository.FavoriteRepository;
import com.gameflix.gameflix.repository.GameRepository;
import com.gameflix.gameflix.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final GameRepository gameRepository;

    public FavoriteController(FavoriteRepository favoriteRepository,
                              UserRepository userRepository,
                              GameRepository gameRepository) {
        this.favoriteRepository = favoriteRepository;
        this.userRepository = userRepository;
        this.gameRepository = gameRepository;
    }

    @GetMapping
    public ResponseEntity<?> getFavorites(@RequestParam String username) {
        if (!userRepository.existsByUsername(username)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        List<Game> games = favoriteRepository.findByUserUsername(username)
                .stream()
                .map(Favorite::getGame)
                .toList();

        return ResponseEntity.ok(games);
    }

    @PostMapping
    public ResponseEntity<String> addFavorite(@RequestParam String username,
                                              @RequestParam Long gameId) {
        Optional<User> user = userRepository.findByUsername(username);
        Optional<Game> game = gameRepository.findById(gameId);

        if (user.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        if (game.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Game not found");
        }

        if (favoriteRepository.existsByUserUsernameAndGameId(username, gameId)) {
            return ResponseEntity.ok("Game is already in My List");
        }

        favoriteRepository.save(new Favorite(user.get(), game.get()));
        return ResponseEntity.status(HttpStatus.CREATED).body("Game added to My List");
    }

    @DeleteMapping
    public ResponseEntity<String> removeFavorite(@RequestParam String username,
                                                 @RequestParam Long gameId) {
        Optional<Favorite> favorite =
                favoriteRepository.findByUserUsernameAndGameId(username, gameId);

        if (favorite.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Favorite not found");
        }

        favoriteRepository.delete(favorite.get());
        return ResponseEntity.ok("Game removed from My List");
    }
}
