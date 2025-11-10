package be.ucll.designexercises.DataProcessingPipeline.hooks;

public class XMLDataProcessorWithHook extends DataProcessorWithHook {
    public void load() {
        System.out.println("Loading XML data...");
    }

    public void transform() {
        System.out.println("Transforming XML data...");
    }

    public void save() {
        System.out.println("Saving XML data...");
    }
}
