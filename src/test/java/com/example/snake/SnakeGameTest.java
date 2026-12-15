package com.example.snake;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SnakeGameTest {

    @Test
    void applicationClassCanBeLoaded() {
        assertTrue(
            SnakeGame.class.getName().endsWith("SnakeGame")
        );
    }
}
