package racingcar.domain;

public class RacingCar {

    private final String carName;
    private final int forwardCount;

    public RacingCar(String carName) {
        if (carName == null || carName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
        }
        if (carName.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 최대 5자입니다.");
        }
        this.carName = carName;
        this.forwardCount = 0;
    }
}