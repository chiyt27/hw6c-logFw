package chiyt;

public class AI {
    // 取得 "app.game.ai" 日誌器，名為 log 屬性
    var log = getLogger("app.game.ai");
    var name;

    // constructor
    AI(name) {
        this.name = name;
    }

    // 模擬 AI 決策，請日誌器撰寫日誌訊息，並做適當的訊息分級。
    makeDecision() {
        log.trace("{name} starts making decisions...");

        log.warn("{name} decides to give up.");
        log.error("Something goes wrong when AI gives up.");

        log.trace("{name} completes its decision.");
    }

    getName() {
        return name;
    }
}
