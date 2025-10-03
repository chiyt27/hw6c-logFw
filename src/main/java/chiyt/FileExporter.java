package chiyt;

import java.io.FileWriter;
import java.io.IOException;

public class FileExporter implements Exporter {
    private final String fileName;

    public FileExporter(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void export(String formattedMessage) {
        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write(formattedMessage);
            fw.write(System.lineSeparator());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}


