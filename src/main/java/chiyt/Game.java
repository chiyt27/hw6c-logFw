package chiyt;

public class Game {
    // 取得 "app.game" 日誌器，名為 log 屬性
    var log = getLogger("app.game");

    // 四個 AI 玩家，依序命名為 AI 1~4。
    var players = {new AI("AI 1"), new AI("AI 2"), new AI("AI 3"), new AI("AI 4")};

    // 模擬遊戲執行，請日誌器撰寫日誌訊息，並且做適當的訊息分級。
    start() {
        log.info("The game begins.");

        // 每個 AI 玩家輪流做決策
        for (var ai: players) {
            log.trace("The player *{ai.getName()}* begins his turn.");
            ai.makeDecision();
            log.trace("The player *{ai.getName()}* finishes his turn.");
        }

        log.debug("Game ends.");
    }
}
