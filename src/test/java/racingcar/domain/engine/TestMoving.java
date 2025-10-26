package racingcar.domain.engine;

public enum TestMoving {
    GO(true),
    STOP(false);

    private final boolean move;

    TestMoving(boolean move) {
        this.move = move;
    }

    public boolean canMove() {
        return move;
    }

}
