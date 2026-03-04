package za.co.dante;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class OutputWriter {

    public void write(String inputFileName, List<String> lines) throws IOException {

        // Always write to target folder
        String outputFileName = "target/" +
                inputFileName.substring(inputFileName.lastIndexOf("/") + 1)
                        .replace(".xml", ".out");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {

            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
}
