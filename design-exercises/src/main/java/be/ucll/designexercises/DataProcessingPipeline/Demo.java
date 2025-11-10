package be.ucll.designexercises.DataProcessingPipeline;

import be.ucll.designexercises.DataProcessingPipeline.classes.CSVDataProcessor;
import be.ucll.designexercises.DataProcessingPipeline.classes.DataProcessor;
import be.ucll.designexercises.DataProcessingPipeline.classes.JSONDataProcessor;
import be.ucll.designexercises.DataProcessingPipeline.classes.XMLProcessor;

public class Demo {
    public static void main(String[] args) {
        DataProcessor csvProcessor = new CSVDataProcessor();
        DataProcessor jsonProcessor = new JSONDataProcessor();
        DataProcessor xmlProcessor = new XMLProcessor();

        System.out.println("\nProcessing CSV Data...");
        csvProcessor.process();

        System.out.println("\nProcessing JSON Data...");
        jsonProcessor.process();

        System.out.println("\nProcessing XML Data...");
        xmlProcessor.process();
    }
}
