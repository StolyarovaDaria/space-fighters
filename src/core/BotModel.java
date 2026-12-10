package core;
import weka.classifiers.Classifier;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import java.util.ArrayList;

public class BotModel {
    private Classifier classifier;
    private Instances header;
    private boolean loaded = false;
    public BotModel(String modelPath) {
        try {
            classifier = (Classifier) weka.core.SerializationHelper.read(modelPath);
            header = buildHeader();
            loaded = true;
            System.out.println("Модель ИИ успешно загружена");
        } catch (Exception e) {
            System.err.println("Не удалось загрузить модель: " + e.getMessage());
            loaded = false;
        }
    }
    public int predict(double[] state) {
        if (!loaded) return 0;
        try {
            Instance inst = new DenseInstance(9);
            inst.setDataset(header);
            for (int i = 0; i < 8; i++) {
                inst.setValue(i, state[i]);
            }
            double pred = classifier.classifyInstance(inst);
            return (int) pred;
        } catch (Exception e) {
            return 0;
        }
    }
    public boolean isLoaded() { return loaded; }
    private Instances buildHeader() {
        ArrayList<Attribute> attrs = new ArrayList<>();
        for (int i = 0; i < 8; i++) attrs.add(new Attribute("s" + i));

        ArrayList<String> actions = new ArrayList<>();
        actions.add("0"); actions.add("1"); actions.add("2");
        actions.add("3"); actions.add("4");

        attrs.add(new Attribute("action", actions));

        Instances h = new Instances("bot", attrs, 0);
        h.setClassIndex(8);
        return h;
    }
}
