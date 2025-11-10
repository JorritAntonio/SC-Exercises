package be.ucll.designexercises.DataProcessingPipeline.classes;

public class CSVDataProcessor extends DataProcessor {
    public void load() {
        System.out.println("Loading CSV data...");
    }

    public void transform() {
        System.out.println("Transforming CSV data to all CAPS...");
    }

    public void save() {
        System.out.println("Saving CSV data...");
    }
}
