package za.co.dante;

import java.util.List;

public class App {

    public static void main(String[] args) {

        try {
            FileHandler fileHandler = new FileHandler();
            RecipeProcessor processor = new RecipeProcessor();

            // Load both recipes
            Recipe localRecipe = fileHandler.loadLocalXml(args[0]);
            Recipe remoteRecipe = fileHandler.loadRemoteXml(args[1]);

            // Process both
            List<String> localOutput = processor.buildOutput(localRecipe);
            List<String> remoteOutput = processor.buildOutput(remoteRecipe);

            // Write .out files
            OutputWriter writer = new OutputWriter();

            writer.write(args[0], localOutput);
            writer.write(args[1], remoteOutput);

            System.out.println("Processing complete. .out files generated.");

        } catch (Exception e) {
            System.out.println("Error occurred while processing:");
            e.printStackTrace();
        }
    }
}
