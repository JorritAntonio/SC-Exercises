package be.ucll.designexercises.DataProcessingPipeline.hooks;

public class CSVDataProcessorWithHook extends DataProcessorWithHook {
    public void load() {
        System.out.println("Loading CSV data...");
    }

    public void transform() {
        System.out.println("Transforming CSV data to all CAPS...");
    }

    public void save() {
        System.out.println("Saving CSV data...");
    }

    @Override
    boolean processDone() {
        return true;
    }
}
