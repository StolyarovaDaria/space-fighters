package ui;

import core.GameManager;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

public class HUDRenderer {

    private final Font font = new Font("Arial", Font.BOLD, 18);
    private final Font comboFont = new Font("Arial", Font.BOLD, 24);
    private final Font statsFont = new Font("Arial", Font.PLAIN, 16);

    public void draw(Graphics2D g, GameManager manager) {
        g.setFont(font);
        g.setColor(Color.WHITE);

        g.drawString("Score: " + manager.getScoreManager().getScore(), 20, 30);
        g.drawString("High: " + manager.getScoreManager().getHighScore(), 20, 55);

        String waveText = "Wave: " + manager.getSpawnManager().getWave();
        g.drawString(waveText, 680, 30);

        g.setColor(Color.YELLOW);
        g.drawString("Coins: " + manager.getUpgradeManager().getCoins(), 680, 55);

        int hp = manager.getPlayer().getHp();

        int maxHp = manager.getPlayer().getMaxHp();

        int hpWidth = (int) (200 * ((double) hp / maxHp));

        g.setColor(Color.RED);
        g.drawRect(20, 70, 200, 20);

        g.setColor(Color.GREEN);
        g.fillRect(20, 70, hpWidth, 20);

        g.setColor(Color.WHITE);
        g.drawString("HP: " + hp + "/" + maxHp, 230, 86);

        g.setFont(statsFont);
        g.setColor(new Color(180, 180, 180));
        g.drawString("Damage: " + manager.getPlayer().getDamage(), 20, 110);
        g.drawString("Speed: " + manager.getPlayer().getSpeed(), 20, 130);
        int combo = manager.getComboManager().getCombo();

        if (combo > 1) {
            g.setFont(comboFont);
            g.setColor(Color.YELLOW);
            g.drawString("COMBO x" + combo, 20, 160);
        }
        g.setFont(statsFont);
        g.setColor(new Color(180, 180, 180));

        core.BotEnvironment env = manager.getBotEnv();
        if (env != null) {
            core.BotDataCollector dc = env.getDataCollector();
            if (dc != null) {
                String rec = dc.isRecording() ? "REC" : "OFF";
                g.drawString("AI data: " + rec + " (" + dc.getSampleCount() + ")", 20, 580);
            }
        }
    }
}
