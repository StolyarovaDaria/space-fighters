package core;

import weka.classifiers.trees.J48;
import weka.core.Instances;
import weka.core.converters.CSVLoader;
import weka.filters.Filter;
import weka.filters.unsupervised.attribute.NumericToNominal;
import java.io.File;

public class TrainBotModel {
    public static void main(String[] args) {
        try {
            CSVLoader loader = new CSVLoader();
            loader.setNoHeaderRowPresent(true);
            loader.setSource(new File("bot_training_data.csv"));
            Instances data = loader.getDataSet();
            NumericToNominal filter = new NumericToNominal();
            filter.setAttributeIndices("last");
            filter.setInputFormat(data);
            data = Filter.useFilter(data, filter);
            data.setClassIndex(data.numAttributes() - 1);
            J48 tree = new J48();
            tree.buildClassifier(data);
            weka.core.SerializationHelper.write("bot_model.model", tree);
            System.out.println("Модель успешно обучена и сохранена: bot_model.model");
            System.out.println("Всего использовано записей: " + data.numInstances());

        } catch (Exception e) {
            System.err.println("Ошибка при обучении модели:");
            e.printStackTrace();
        }
    }
}
