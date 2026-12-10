package entities;

public class BotEnemy extends Enemy {
    private final BotBrain brain;
    private final WorldView world;
    private double botSpeed = 3.0;

    public BotEnemy(double x, double y, BotBrain brain, WorldView world) {
        super(x, y, 1.0, 100, 10);
        this.brain = brain;
        this.world = world;
        width = height = 40;
        canStop = false;
        dx = 0;
        dy = 0;
    }

    @Override
    public void update() {
        if (brain != null) {
            double[] state = buildState();
            int action = brain.decide(state);
            applyAction(action);
        } else {
            dx = 0;
            dy = 0;
        }

        x += dx;
        y += dy;
        clampToWorld();

        long now = System.currentTimeMillis();
        if (now - lastShotTime >= SHOOT_INTERVAL_MS) {
            lastShotTime = now;
            fire();
        }
    }

    private double[] buildState() {
        double[] s = new double[8];
        s[0] = x / 800.0;
        s[1] = y / 600.0;

        Entity enemy = (world != null) ? world.getNearestEnemy(x, y) : null;
        if (enemy != null) {
            s[2] = (enemy.getBounds().getCenterX() - x) / 800.0;
            s[3] = (enemy.getBounds().getCenterY() - y) / 600.0;
            s[7] = 1.0;
        } else {
            s[2] = 0; s[3] = 0; s[7] = 0;
        }

        Entity bullet = (world != null) ? world.getNearestBullet(x, y) : null;
        if (bullet != null) {
            s[4] = (bullet.getBounds().getCenterX() - x) / 800.0;
            s[5] = (bullet.getBounds().getCenterY() - y) / 600.0;
        } else {
            s[4] = 0; s[5] = 0;
        }

        s[6] = (double) hp / 100.0;
        return s;
    }

    private void applyAction(int action) {
        switch (action) {
            case 0 -> { dx = 0; dy = 0; }
            case 1 -> { dx = -botSpeed; dy = 0; }
            case 2 -> { dx =  botSpeed; dy = 0; }
            case 3 -> { dx = 0; dy = -botSpeed; }
            case 4 -> { dx = 0; dy =  botSpeed; }
            default -> { dx = 0; dy = 0; }
        }
    }

    private void clampToWorld() {
        if (x < 0) x = 0;
        if (x + width > 800) x = 800 - width;
        if (y < 0) y = 0;
        if (y + height > 600) y = 600 - height;
    }

    @Override
    public int getScoreValue() { return 50; }
}