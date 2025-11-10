package be.ucll.designexercises.DataProcessingPipeline.classes;

public class JSONDataProcessor extends DataProcessor {
    public void load() {
        System.out.println("Loading JSON data...");
    }

    public void transform() {
        System.out.println("Transforming JSON data and adding timestamp...");
    }

    public void save() {
        System.out.println("Saving JSON data...");
    }
}
