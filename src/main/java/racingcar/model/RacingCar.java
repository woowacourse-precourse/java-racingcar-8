package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Objects;

public class RacingCar {

    private final String carName;
    private Integer position = 0;

    public RacingCar(String carName) {
        validate(carName);
        this.carName = carName;
    }

    public boolean canMove() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }

    public void move() {
        this.position++;
    }

    public Integer getPosition() {
        return position;
    }

    public String getCarName() {
        return carName;
    }

    private void validate(String carName) {
        if (carName.isBlank()) {
            throw new IllegalArgumentException("이름이 비었습니다.");
        }
        if (carName.length() > 5) {
            throw new IllegalArgumentException("이름의 길이는 5글자 이하여야 합니다.");
        }
    }

    @Override
    public String toString() {
        return String.format("%s : %s", carName, "-".repeat(position));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RacingCar racingCar = (RacingCar) obj;
        return Objects.equals(carName, racingCar.carName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(carName);
    }

}
