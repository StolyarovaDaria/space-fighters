package core;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BotDataCollector {
    private final String csvPath;
    private final List<double[]> states = new ArrayList<>();
    private final List<Integer> actions = new ArrayList<>();
    private boolean recording = true;
    public BotDataCollector(String csvPath) { this.csvPath = csvPath; }
    public void record(double[] state, int action) {
        if (!recording) return;
        states.add(state.clone());
        actions.add(action);
    }
    public void save() {
        if (states.isEmpty()) return;
        try (BufferedWriter w = new BufferedWriter(new FileWriter(csvPath, true))) {
            for (int i = 0; i < states.size(); i++) {
                double[] s = states.get(i);
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < 8; j++) sb.append(s[j]).append(',');
                sb.append(actions.get(i));
                w.write(sb.toString());
                w.newLine();
            }
        } catch (IOException e) {
            System.err.println("Не удалось сохранить данные: " + e.getMessage());
        }
        reset();
    }
    public void reset() { states.clear(); actions.clear(); }
    public int getSampleCount() { return states.size(); }
    public boolean isRecording() { return recording; }
    public void setRecording(boolean on) { recording = on; }
}
