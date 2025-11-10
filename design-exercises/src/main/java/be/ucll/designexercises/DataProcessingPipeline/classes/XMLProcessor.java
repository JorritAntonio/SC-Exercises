package be.ucll.designexercises.DataProcessingPipeline.classes;

public class XMLProcessor extends DataProcessor {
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
