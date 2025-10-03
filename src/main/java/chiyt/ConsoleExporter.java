package chiyt;

public class ConsoleExporter implements Exporter {
    @Override
    public void export(String formattedMessage) {
        System.out.println(formattedMessage);
    }
}


