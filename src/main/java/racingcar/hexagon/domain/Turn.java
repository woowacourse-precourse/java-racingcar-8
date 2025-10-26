package racingcar.hexagon.domain;

public record Turn(long left) {

    public Turn {
        if (left < 0) {
            throw new IllegalArgumentException("차수는 0보다 작을 수 없습니다");
        }
    }

    public Turn deduct() {
        assertLeft();
        return new Turn(left - 1);
    }

    public boolean isLeft() {
        return left > 0;
    }

    private void assertLeft() {
        if (!isLeft()) {
            throw new IllegalStateException("남은 차수가 없습니다");
        }
    }

}
