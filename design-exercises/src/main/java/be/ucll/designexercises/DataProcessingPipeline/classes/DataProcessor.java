package be.ucll.designexercises.DataProcessingPipeline.classes;

public abstract class DataProcessor {

    public final void process() {
        load();
        transform();
        save();
    }

    abstract void load();

    abstract void transform();

    abstract void save();

}
