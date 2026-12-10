package entities;

public interface WorldView {
    Entity getNearestEnemy(double x, double y);
    Entity getNearestBullet(double x, double y);
}