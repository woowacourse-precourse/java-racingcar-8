package racingcar.domain;

public class StubPolicy implements MovePolicy {

    private final boolean[] script;
    private int idx;

    public StubPolicy(boolean... script) {
        this.script = script;
        this.idx = 0;
    }

    @Override
    public boolean canMove() {
        if (idx >= script.length) {
            return false;
        }
        boolean v = script[idx];
        idx = idx + 1;
        return v;
    }
}
