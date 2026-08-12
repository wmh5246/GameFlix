package com.gameflix.gameflix.config;

import com.gameflix.gameflix.model.Game;
import com.gameflix.gameflix.repository.GameRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadGames(GameRepository gameRepository) {
        return args -> {
            if (gameRepository.count() == 0) {
                gameRepository.save(new Game("Elden Ring", "Action RPG", "PC / PlayStation / Xbox"));
                gameRepository.save(new Game("Minecraft", "Sandbox", "Multi-platform"));
                gameRepository.save(new Game("Cyberpunk 2077", "Action RPG", "PC / PlayStation / Xbox"));
                gameRepository.save(new Game("Baldur's Gate 3", "RPG", "PC / PlayStation / Xbox"));
                gameRepository.save(new Game("Grand Theft Auto V", "Action", "PC / PlayStation / Xbox"));
                gameRepository.save(new Game("The Legend of Zelda: Tears of the Kingdom", "Adventure", "Nintendo Switch"));
            }
        };
    }
}
