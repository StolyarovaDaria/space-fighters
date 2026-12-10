package ui;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
public class InputHandler implements KeyListener {
    private boolean up, down, left, right, shoot;
    private boolean pause, start;
    private boolean diff1, diff2, diff3;
    private boolean upgradeHp, upgradeDamage, upgradeSpeed;
    private boolean menu;
    private boolean pauseConsumed = true;
    private boolean startConsumed = true;
    private boolean upHpConsumed = true, upDmgConsumed = true, upSpdConsumed = true;
    private boolean recordToggle, statsToggle;
    private boolean recordToggleConsumed = true, statsToggleConsumed = true;
    public boolean isUp()    { return up;    }
    public boolean isDown()  { return down;  }
    public boolean isLeft()  { return left;  }
    public boolean isRight() { return right; }
    public boolean isShoot() { return shoot; }
    public boolean isDiff1() { return diff1; }
    public boolean isDiff2() { return diff2; }
    public boolean isDiff3() { return diff3; }
    public boolean isMenu() { return menu; }
    public boolean isPause() {
        if (pause && pauseConsumed) {
            pauseConsumed = false;
            return true;
        }
        return false;
    }
    public boolean isStart() {
        if (start && startConsumed) {
            startConsumed = false;
            return true;
        }
        return false;
    }
    public boolean isUpgradeHp() {
        if (upgradeHp && upHpConsumed) {
            upHpConsumed = false;
            return true;
        }
        return false;
    }
    public boolean isUpgradeDamage() {
        if (upgradeDamage && upDmgConsumed) {
            upDmgConsumed = false;
            return true;
        }
        return false;
    }
    public boolean isUpgradeSpeed() {
        if (upgradeSpeed && upSpdConsumed) {
            upSpdConsumed = false;
            return true;
        }
        return false;
    }
    public boolean isRecordToggle() {
        if (recordToggle && recordToggleConsumed) {
            recordToggleConsumed = false;
            return true;
        }
        return false;
    }
    public boolean isStatsToggle() {
        if (statsToggle && statsToggleConsumed) {
            statsToggleConsumed = false;
            return true;
        }
        return false;
    }
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W, KeyEvent.VK_UP    -> up    = true;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN  -> down  = true;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT  -> left  = true;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> right = true;
            case KeyEvent.VK_SPACE -> shoot = true;
            case KeyEvent.VK_M -> menu = true;
            case KeyEvent.VK_P, KeyEvent.VK_ESCAPE -> pause = true;
            case KeyEvent.VK_ENTER -> start = true;
            case KeyEvent.VK_1 -> diff1 = true;
            case KeyEvent.VK_2 -> diff2 = true;
            case KeyEvent.VK_3 -> diff3 = true;
            case KeyEvent.VK_7 -> upgradeHp = true;
            case KeyEvent.VK_8 -> upgradeDamage = true;
            case KeyEvent.VK_9 -> upgradeSpeed = true;
            case KeyEvent.VK_B -> recordToggle = true;
            case KeyEvent.VK_T -> statsToggle = true;
        }
    }
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W, KeyEvent.VK_UP    -> up    = false;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN  -> down  = false;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT  -> left  = false;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> right = false;
            case KeyEvent.VK_SPACE -> shoot = false;
            case KeyEvent.VK_1 -> diff1 = false;
            case KeyEvent.VK_2 -> diff2 = false;
            case KeyEvent.VK_3 -> diff3 = false;
            case KeyEvent.VK_M -> menu = false;
            case KeyEvent.VK_P, KeyEvent.VK_ESCAPE -> { pause = false; pauseConsumed = true; }
            case KeyEvent.VK_ENTER -> { start = false; startConsumed = true; }
            case KeyEvent.VK_7 -> { upgradeHp = false; upHpConsumed = true; }
            case KeyEvent.VK_8 -> { upgradeDamage = false; upDmgConsumed = true; }
            case KeyEvent.VK_9 -> { upgradeSpeed = false; upSpdConsumed = true; }
            case KeyEvent.VK_B -> { recordToggle = false; recordToggleConsumed = true; }
            case KeyEvent.VK_T -> { statsToggle = false; statsToggleConsumed = true; }

        }
    }
    public void keyTyped(KeyEvent e) {
    }
}



