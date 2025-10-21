package racingcar.domain.car;

public class CarDistance {

    private static final int MIN_DISTANCE = 0;

    private Integer value;

    public CarDistance(final Integer value) {
        validate(value);

        this.value = value;
    }

    public void forward() {
        value++;
    }

    private void validate(final Integer value) {
        if (value < MIN_DISTANCE) {
            throw new IllegalArgumentException("자동차 거리가 0보다 작을 수 없습니다.");
        }
    }

    public Integer getValue() {
        return value;
    }
}
