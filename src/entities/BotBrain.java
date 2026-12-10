package entities;

public interface BotBrain {
    /**
     * @param state 8 нормализованных чисел (формула в разделе 5).
     * @return 0=стоять, 1=влево, 2=вправо, 3=вверх, 4=вниз
     */
    int decide(double[] state);
}