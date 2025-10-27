package racingcar.model;

public record PlayCount(
        int count
) {
    private static final int MIN_COUNT = 1;

    public PlayCount {
        if (count < MIN_COUNT) {
            throw new IllegalArgumentException(String.format("플레이 횟수는 %d 이상이어야 합니다.", MIN_COUNT));
        }
    }
}
