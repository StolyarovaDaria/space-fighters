package ui;

import core.GameManager;
import core.BotEnvironment;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class BotStatsRenderer {

    private final Font titleFont = new Font("Arial", Font.BOLD, 32);
    private final Font font = new Font("Arial", Font.PLAIN, 20);
    private final Font smallFont = new Font("Arial", Font.PLAIN, 16);

    public void draw(Graphics2D g, GameManager manager) {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, 800, 600);

        g.setColor(Color.CYAN);
        g.setFont(titleFont);
        g.drawString("AI BOT STATISTICS", 220, 100);

        g.setFont(font);
        g.setColor(Color.WHITE);

        BotEnvironment env = manager.getBotEnv();

        if (env != null) {
            g.drawString("Bot is active", 250, 180); // Временная заглушка
        } else {
            g.drawString("Bot environment: not available", 250, 180);
        }

        g.setFont(smallFont);
        g.setColor(Color.LIGHT_GRAY);
        g.drawString("B - toggle recording", 250, 340);
        g.drawString("T - close this screen", 250, 370);
    }
}