package racingcar.domain.car;

import java.util.Objects;

public class MoveCount implements Comparable<MoveCount>{
    private static final int FIXED_MOVE = 1;
    private final int count;

    private MoveCount(int count) {
        this.count = count;
    }
    public static MoveCount zero() {
        return new MoveCount(0);
    }
    public static MoveCount of(int count) {
        return new MoveCount(count);
    }

    public int getCount() {
        return count;
    }

    public MoveCount increase() {
        return new MoveCount(this.count + FIXED_MOVE);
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

    @Override
    public int compareTo(MoveCount o) {
        return Integer.compare(this.count, o.count);
    }
}
