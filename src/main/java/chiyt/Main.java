package chiyt;

public class Main {
    public static void main(String[] args) {
        Logger root = new Logger(
                "Root",
                Level.DEBUG,
                null,
                new ConsoleExporter(),
                new StandardLayout()
        );

        Logger gameLogger = new Logger(
                "app.game",
                Level.INFO,
                root,
                new CompositeExporter(
                        new ConsoleExporter(),
                        new CompositeExporter(
                                new FileExporter("game.log"),
                                new FileExporter("game.backup.log")
                        )
                ),
                null
        );

        Logger aiLogger = new Logger(
                "app.game.ai",
                Level.TRACE,
                gameLogger,
                null,
                new StandardLayout()
        );

        LogManager.declareLoggers(root, gameLogger, aiLogger);

        Game game = new Game();
        game.start();
    }
}
