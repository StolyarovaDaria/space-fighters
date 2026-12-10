package core;
import entities.BotBrain;

public class WekaBotBrain implements BotBrain {
    private final BotModel model;
    private final String modelName;

    public WekaBotBrain(String modelPath) {
        this.model = new BotModel(modelPath);
        this.modelName = modelPath;
    }

    @Override
    public int decide(double[] state) {
        return model.predict(state);
    }

    public boolean isLoaded() { return model.isLoaded(); }
    public String getModelName() { return modelName; }
}
