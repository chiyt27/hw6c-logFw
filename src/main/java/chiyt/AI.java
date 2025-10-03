package chiyt;

public class AI {
    private final Logger log = LogManager.getLogger("app.game.ai");
    private final String name;

    public AI(String name) {
        this.name = name;
    }

    public void makeDecision() {
        log.trace(name + " starts making decisions...");

        log.warn(name + " decides to give up.");
        log.error("Something goes wrong when AI gives up.");

        log.trace(name + " completes its decision.");
    }

    public String getName() {
        return name;
    }
}
