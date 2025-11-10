package be.ucll.designexercises.DataProcessingPipeline.hooks;

public abstract class DataProcessorWithHook {
    public final void process() {
        load();
        if (validateData()) {
            transform();
            save();
        } else {
            System.out.println("Error");
        }

    }

    abstract void load();

    abstract void transform();

    abstract void save();

    boolean processDone() {
        return false;
    }

    void redoProcess() {

    }

    boolean validateData() {
        return true;
    }
}
