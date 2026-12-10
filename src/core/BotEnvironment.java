package core;

import entities.Entity;
import entities.Player;
import entities.BotBrain;
import entities.WorldView;
import entities.BotEnemy;
import ui.InputHandler;
import java.util.List;
public class BotEnvironment implements WorldView {
    private final GameManager manager;
    private final BotDataCollector dataCollector;
    private BotBrain botBrain = null;
    private String botModelName = "none";
    public BotEnvironment(GameManager manager) {
        this.manager = manager;
        this.dataCollector = new BotDataCollector("bot_training_data.csv");
    }
    public void collectData(Player player, InputHandler input) {
        double[] state = buildStateForPlayer(player);
        int action = currentPlayerAction(input);
        dataCollector.record(state, action);
    }
    public void save() { dataCollector.save(); }
    public BotDataCollector getDataCollector() { return dataCollector; }
    public String getBotModelName() { return botModelName; }
    public void setBotBrain(BotBrain brain) {
        this.botBrain = brain;
        if (brain instanceof WekaBotBrain) {
            this.botModelName = ((WekaBotBrain) brain).getModelName();
        }
    }

    public void spawnBot() {
        BotEnemy bot = new BotEnemy(400, 50, botBrain, this);
        manager.addEntity(bot);
    }
    private int currentPlayerAction(InputHandler input) {
        if (input.isLeft()) return 1;
        if (input.isRight()) return 2;
        if (input.isUp()) return 3;
        if (input.isDown()) return 4;
        return 0;
    }
    private double[] buildStateForPlayer(Player player) {
        double[] s = new double[8];
        double px = player.getX() + player.getBounds().getWidth() / 2.0;
        double py = player.getY() + player.getBounds().getHeight() / 2.0;
        s[0] = px / 800.0;
        s[1] = py / 600.0;

        Entity enemy = getNearestEnemy(px, py);
        if (enemy != null) {
            s[2] = (enemy.getBounds().getCenterX() - px) / 800.0;
            s[3] = (enemy.getBounds().getCenterY() - py) / 600.0;
            s[7] = 1.0;
        } else { s[2] = 0; s[3] = 0; s[7] = 0; }

        Entity bullet = getNearestBullet(px, py);
        if (bullet != null) {
            s[4] = (bullet.getBounds().getCenterX() - px) / 800.0;
            s[5] = (bullet.getBounds().getCenterY() - py) / 600.0;
        } else { s[4] = 0; s[5] = 0; }

        s[6] = (double) player.getHp() / player.getMaxHp();
        return s;
    }
    @Override
    public Entity getNearestEnemy(double x, double y) {
        Entity best = null;
        double bestD = Double.MAX_VALUE;
        List<Entity> list = manager.getEntities();
        for (Entity e : list) {
            if (!(e instanceof entities.Enemy) || !e.isAlive()) continue;
            double dx = e.getBounds().getCenterX() - x;
            double dy = e.getBounds().getCenterY() - y;
            double d = dx * dx + dy * dy;
            if (d < bestD) { bestD = d; best = e; }
        }
        return best;
    }
    @Override
    public Entity getNearestBullet(double x, double y) {
        Entity best = null;
        double bestD = Double.MAX_VALUE;
        List<Entity> list = manager.getEntities();
        for (Entity e : list) {
            if (!(e instanceof entities.Bullet) || !e.isAlive()) continue;
            if (((entities.Bullet) e).isFromPlayer()) continue;
            double dx = e.getBounds().getCenterX() - x;
            double dy = e.getBounds().getCenterY() - y;
            double d = dx * dx + dy * dy;
            if (d < bestD) { bestD = d; best = e; }
        }
        return best;
    }
    public void activateBot() {
        if (botBrain == null) {
            setBotBrain(new WekaBotBrain("bot_model.model"));
        }
        spawnBot();
    }
}
