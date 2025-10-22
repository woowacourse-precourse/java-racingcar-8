package racingcar.domain.car;

import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MoveCount moveCount)) return false;
        return count == moveCount.count;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(count);
    }
}
