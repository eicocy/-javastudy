package com.itheima.snake;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("贪吃蛇小游戏");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(new GamePanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static class GamePanel extends JPanel {
        private static final int CELL_SIZE = 24;
        private static final int COLS = 25;
        private static final int ROWS = 20;
        private static final int HEADER_HEIGHT = 44;
        private static final int TIMER_DELAY = 110;

        private static final Color BACKGROUND = new Color(23, 28, 35);
        private static final Color GRID = new Color(41, 49, 60);
        private static final Color SNAKE_HEAD = new Color(90, 214, 134);
        private static final Color SNAKE_BODY = new Color(50, 169, 104);
        private static final Color FOOD = new Color(239, 86, 86);
        private static final Color TEXT = new Color(236, 241, 245);
        private static final Color MUTED_TEXT = new Color(162, 174, 186);

        private final Random random = new Random();
        private final List<Point> snake = new ArrayList<>();
        private final Timer timer;

        private Direction direction = Direction.RIGHT;
        private Direction nextDirection = Direction.RIGHT;
        private Point food;
        private int score;
        private boolean running;
        private boolean paused;
        private boolean gameOver;

        GamePanel() {
            setPreferredSize(new Dimension(COLS * CELL_SIZE, ROWS * CELL_SIZE + HEADER_HEIGHT));
            setBackground(BACKGROUND);
            setFocusable(true);
            bindKeys();

            timer = new Timer(TIMER_DELAY, event -> {
                if (running && !paused) {
                    moveSnake();
                }
                repaint();
            });

            startGame();
        }

        private void bindKeys() {
            InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
            ActionMap actionMap = getActionMap();

            bindDirection(inputMap, actionMap, "UP", Direction.UP);
            bindDirection(inputMap, actionMap, "W", Direction.UP);
            bindDirection(inputMap, actionMap, "DOWN", Direction.DOWN);
            bindDirection(inputMap, actionMap, "S", Direction.DOWN);
            bindDirection(inputMap, actionMap, "LEFT", Direction.LEFT);
            bindDirection(inputMap, actionMap, "A", Direction.LEFT);
            bindDirection(inputMap, actionMap, "RIGHT", Direction.RIGHT);
            bindDirection(inputMap, actionMap, "D", Direction.RIGHT);

            inputMap.put(KeyStroke.getKeyStroke("SPACE"), "togglePause");
            actionMap.put("togglePause", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (!gameOver) {
                        paused = !paused;
                        repaint();
                    }
                }
            });

            inputMap.put(KeyStroke.getKeyStroke("R"), "restart");
            actionMap.put("restart", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    startGame();
                }
            });
        }

        private void bindDirection(InputMap inputMap, ActionMap actionMap, String key, Direction newDirection) {
            inputMap.put(KeyStroke.getKeyStroke(key), newDirection.name());
            actionMap.put(newDirection.name(), new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (!direction.isOpposite(newDirection)) {
                        nextDirection = newDirection;
                    }
                }
            });
        }

        private void startGame() {
            snake.clear();
            int startX = COLS / 2;
            int startY = ROWS / 2;
            snake.add(new Point(startX, startY));
            snake.add(new Point(startX - 1, startY));
            snake.add(new Point(startX - 2, startY));

            direction = Direction.RIGHT;
            nextDirection = Direction.RIGHT;
            score = 0;
            running = true;
            paused = false;
            gameOver = false;
            placeFood();

            if (!timer.isRunning()) {
                timer.start();
            }
            repaint();
        }

        private void moveSnake() {
            direction = nextDirection;
            Point head = snake.get(0);
            Point newHead = new Point(head.x + direction.dx, head.y + direction.dy);

            if (hitsWall(newHead) || hitsBody(newHead)) {
                running = false;
                gameOver = true;
                return;
            }

            snake.add(0, newHead);

            if (newHead.equals(food)) {
                score += 10;
                placeFood();
            } else {
                snake.remove(snake.size() - 1);
            }
        }

        private boolean hitsWall(Point point) {
            return point.x < 0 || point.x >= COLS || point.y < 0 || point.y >= ROWS;
        }

        private boolean hitsBody(Point point) {
            for (Point bodyPart : snake) {
                if (bodyPart.equals(point)) {
                    return true;
                }
            }
            return false;
        }

        private void placeFood() {
            Point nextFood;
            do {
                nextFood = new Point(random.nextInt(COLS), random.nextInt(ROWS));
            } while (snake.contains(nextFood));
            food = nextFood;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            drawHeader(g2);
            drawBoard(g2);
            drawFood(g2);
            drawSnake(g2);
            drawOverlay(g2);

            g2.dispose();
        }

        private void drawHeader(Graphics2D g2) {
            g2.setColor(new Color(31, 38, 47));
            g2.fillRect(0, 0, getWidth(), HEADER_HEIGHT);

            g2.setColor(TEXT);
            g2.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
            g2.drawString("贪吃蛇", 16, 28);

            g2.setFont(new Font("Microsoft YaHei", Font.PLAIN, 14));
            g2.drawString("分数: " + score, 124, 28);

            g2.setColor(MUTED_TEXT);
            g2.drawString("方向键/WASD 移动  空格暂停  R重新开始", 230, 28);
        }

        private void drawBoard(Graphics2D g2) {
            g2.setColor(BACKGROUND);
            g2.fillRect(0, HEADER_HEIGHT, COLS * CELL_SIZE, ROWS * CELL_SIZE);

            g2.setColor(GRID);
            for (int x = 0; x <= COLS; x++) {
                int px = x * CELL_SIZE;
                g2.drawLine(px, HEADER_HEIGHT, px, HEADER_HEIGHT + ROWS * CELL_SIZE);
            }
            for (int y = 0; y <= ROWS; y++) {
                int py = HEADER_HEIGHT + y * CELL_SIZE;
                g2.drawLine(0, py, COLS * CELL_SIZE, py);
            }
        }

        private void drawFood(Graphics2D g2) {
            int x = food.x * CELL_SIZE;
            int y = HEADER_HEIGHT + food.y * CELL_SIZE;
            g2.setColor(FOOD);
            g2.fillOval(x + 5, y + 5, CELL_SIZE - 10, CELL_SIZE - 10);

            g2.setColor(new Color(255, 180, 180, 120));
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(x + 3, y + 3, CELL_SIZE - 6, CELL_SIZE - 6);
        }

        private void drawSnake(Graphics2D g2) {
            for (int i = snake.size() - 1; i >= 0; i--) {
                Point part = snake.get(i);
                int x = part.x * CELL_SIZE;
                int y = HEADER_HEIGHT + part.y * CELL_SIZE;

                g2.setColor(i == 0 ? SNAKE_HEAD : SNAKE_BODY);
                g2.fillRoundRect(x + 2, y + 2, CELL_SIZE - 4, CELL_SIZE - 4, 8, 8);
            }
        }

        private void drawOverlay(Graphics2D g2) {
            if (!paused && !gameOver) {
                return;
            }

            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, HEADER_HEIGHT, getWidth(), getHeight() - HEADER_HEIGHT);

            String title = gameOver ? "游戏结束" : "已暂停";
            String tip = gameOver ? "按 R 重新开始" : "按空格继续";

            g2.setFont(new Font("Microsoft YaHei", Font.BOLD, 34));
            drawCenteredText(g2, title, HEADER_HEIGHT + 190, TEXT);

            g2.setFont(new Font("Microsoft YaHei", Font.PLAIN, 18));
            drawCenteredText(g2, tip, HEADER_HEIGHT + 230, MUTED_TEXT);
        }

        private void drawCenteredText(Graphics2D g2, String text, int y, Color color) {
            FontMetrics metrics = g2.getFontMetrics();
            int x = (getWidth() - metrics.stringWidth(text)) / 2;
            g2.setColor(color);
            g2.drawString(text, x, y);
        }
    }

    private enum Direction {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        private final int dx;
        private final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        private boolean isOpposite(Direction other) {
            return dx + other.dx == 0 && dy + other.dy == 0;
        }
    }
}
