package chiyt;

public class Main {
    public static void main(String[] args) {
        // 定義根日誌器
        var root = new Logger(
                        LevelThreshold = "DEBUG",
                        exporter = new ConsoleExporter(),
                        layout = new StandardLayout());

        // 定義 app.game 日誌器，繼承根日誌器並覆寫分級門檻和輸出器
        var gameLogger = new Logger(levelThreshold = INFO,
                                    parent = root,
                                    name = "app.game",
                                    exporter = new CompositeExporter(
                                                    new ConsoleExporter(),
                                                    new CompositeExporter(
                                                        new FileExporter("game.log"),
                                                        new FileExporter("game.backup.log")
                                                    ))
                                    );

        // 定義 app.game.ai 日誌器，繼承 app.game 日誌器並覆寫分級門檻
        var aiLogger = new Logger(
                LevelThreshold = TRACE,
                parent = gameLogger,
                name = "app.game.ai",
                layout = new StandardLayout());

        // 配置剛定義好的三個日誌器
        declareLoggers(root, gameLogger, aiLogger);

        // 創建遊戲物件，並執行遊戲
        Game game = new Game();
        game.start();
    }
}
