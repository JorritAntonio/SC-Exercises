package be.ucll.designexercises.DataProcessingPipeline.hooks;

public class JSONDataProcessorWithHook extends DataProcessorWithHook {
    public void load() {
        System.out.println("Loading JSON data...");
    }

    public void transform() {
        System.out.println("Transforming JSON data...");
    }

    public void save() {
        System.out.println("Saving JSON data...");
    }
}
