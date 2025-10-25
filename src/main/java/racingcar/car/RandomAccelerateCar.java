package racingcar.car;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Objects;

public class RandomAccelerateCar implements Car {
    private static final int ACCELERATION_THRESHOLD = 4;
    private static final int CAR_NAME_LENGTH_LIMIT = 5;

    private final String name;
    private int position;

    private RandomAccelerateCar(String name, int initialPosition) {
        this.name = name;
        this.position = initialPosition;
    }

    public static RandomAccelerateCar create(String carName) {
        validate(carName);
        return new RandomAccelerateCar(carName, 0);
    }

    @Override
    public void run() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        if (randomNumber >= ACCELERATION_THRESHOLD) accelerate();
    }

    private void accelerate() {
        position++;
    }

    @Override
    public int getPosition() {
        return position;
    }

    @Override
    public String getName() {
        return name;
    }

    public static void validate(String carName) {
        if(carName == null || carName.isEmpty())
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        if(carName.length() > CAR_NAME_LENGTH_LIMIT)
            throw new IllegalArgumentException("자동차 이름은 5자 이상이여야 합니다.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RandomAccelerateCar that = (RandomAccelerateCar) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
