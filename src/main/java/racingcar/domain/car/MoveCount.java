package racingcar.domain.car;

public class MoveCount {
    private final int count;

    public MoveCount(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public MoveCount increase() {
        return new MoveCount(this.count + 1);
    }
}
