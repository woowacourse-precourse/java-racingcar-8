package racingcar;

public class TotalMoveCount {

    private static final int MIN_MOVE_COUNT = 1;

    private final int totalMoveCount;

    private TotalMoveCount(int totalMoveCount) {
        this.totalMoveCount = totalMoveCount;
    }

    public static TotalMoveCount of(int totalMoveCount) {
        validateTotalMoveCount(totalMoveCount);
        return new TotalMoveCount(totalMoveCount);
    }

    private static void validateTotalMoveCount(int totalMoveCount) {
        if (totalMoveCount < MIN_MOVE_COUNT) {
            throw new IllegalArgumentException("이동 횟수는 1 이상이어야 합니다.");
        }
    }

    public int getInt() {
        return totalMoveCount;
    }

}
