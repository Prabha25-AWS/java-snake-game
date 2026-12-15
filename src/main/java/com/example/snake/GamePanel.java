package com.example.snake;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class GamePanel extends JPanel {

    private static final int TILE_SIZE = 25;
    private static final int COLUMNS = 24;
    private static final int ROWS = 20;
    private static final int WIDTH = COLUMNS * TILE_SIZE;
    private static final int HEIGHT = ROWS * TILE_SIZE;
    private static final int TOTAL_TILES = COLUMNS * ROWS;

    private final int[] snakeX = new int[TOTAL_TILES];
    private final int[] snakeY = new int[TOTAL_TILES];

    private final Random random = new Random();
    private final Timer timer;

    private int bodyLength;
    private int foodX;
    private int foodY;
    private int score;

    private char direction = 'R';

    private boolean running;
    private boolean gameOver;

    public GamePanel() {

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new GameKeyAdapter());

        startGame();

        timer = new Timer(120, this::gameTick);
        timer.start();
    }

    private void startGame() {

        bodyLength = 4;
        score = 0;
        direction = 'R';
        gameOver = false;
        running = true;

        int startX = (COLUMNS / 2) * TILE_SIZE;
        int startY = (ROWS / 2) * TILE_SIZE;

        for (int i = 0; i < bodyLength; i++) {
            snakeX[i] = startX - (i * TILE_SIZE);
            snakeY[i] = startY;
        }

        placeFood();
    }

    private void placeFood() {

        foodX = random.nextInt(COLUMNS) * TILE_SIZE;
        foodY = random.nextInt(ROWS) * TILE_SIZE;

        for (int i = 0; i < bodyLength; i++) {

            if (snakeX[i] == foodX && snakeY[i] == foodY) {
                placeFood();
                return;
            }
        }
    }

    private void gameTick(java.awt.event.ActionEvent event) {

        if (running) {
            move();
            checkFood();
            checkCollisions();
        }

        repaint();
    }

    private void move() {

        for (int i = bodyLength; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        switch (direction) {

            case 'U' -> snakeY[0] -= TILE_SIZE;
            case 'D' -> snakeY[0] += TILE_SIZE;
            case 'L' -> snakeX[0] -= TILE_SIZE;
            case 'R' -> snakeX[0] += TILE_SIZE;

            default -> {
            }
        }
    }

    private void checkFood() {

        if (snakeX[0] == foodX && snakeY[0] == foodY) {

            bodyLength++;
            score += 10;

            placeFood();
        }
    }

    private void checkCollisions() {

        if (snakeX[0] < 0 || snakeX[0] >= WIDTH
                || snakeY[0] < 0 || snakeY[0] >= HEIGHT) {

            endGame();
            return;
        }

        for (int i = 1; i < bodyLength; i++) {

            if (snakeX[0] == snakeX[i]
                    && snakeY[0] == snakeY[i]) {

                endGame();
                return;
            }
        }
    }

    private void endGame() {

        running = false;
        gameOver = true;

        timer.stop();
    }

    private void restartGame() {

        startGame();

        timer.start();

        requestFocusInWindow();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {

        super.paintComponent(graphics);

        graphics.setColor(Color.RED);
        graphics.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);

        for (int i = 0; i < bodyLength; i++) {

            graphics.setColor(
                    i == 0
                            ? new Color(0, 220, 90)
                            : new Color(0, 150, 65)
            );

            graphics.fillRoundRect(
                    snakeX[i],
                    snakeY[i],
                    TILE_SIZE,
                    TILE_SIZE,
                    8,
                    8
            );
        }

        graphics.setColor(Color.WHITE);
        graphics.setFont(new Font("Arial", Font.BOLD, 18));

        graphics.drawString("Score: " + score, 10, 22);

        if (gameOver) {

            graphics.setFont(new Font("Arial", Font.BOLD, 36));

            String message = "Game Over";

            int messageWidth =
                    graphics.getFontMetrics().stringWidth(message);

            graphics.drawString(
                    message,
                    (WIDTH - messageWidth) / 2,
                    HEIGHT / 2 - 10
            );

            graphics.setFont(new Font("Arial", Font.PLAIN, 18));

            String restart = "Press SPACE to restart";

            int restartWidth =
                    graphics.getFontMetrics().stringWidth(restart);

            graphics.drawString(
                    restart,
                    (WIDTH - restartWidth) / 2,
                    HEIGHT / 2 + 25
            );
        }
    }

    private class GameKeyAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent event) {

            switch (event.getKeyCode()) {

                case KeyEvent.VK_UP:
                    if (direction != 'D') direction = 'U';
                    break;

                case KeyEvent.VK_DOWN:
                    if (direction != 'U') direction = 'D';
                    break;

                case KeyEvent.VK_LEFT:
                    if (direction != 'R') direction = 'L';
                    break;

                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') direction = 'R';
                    break;

                case KeyEvent.VK_SPACE:
                    if (gameOver) restartGame();
                    break;

                default:
                    break;
            }
        }
    }
}
