package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.dto.CarDto;

public class Car {

    private static final int MOVE_THRESHOLD = 4;
    private static final int RANDOM_MIN_NUMBER = 0;
    private static final int RANDOM_MAX_NUMBER = 9;

    private final Name name;
    private Position position;

    public Car(Name name) {
        this.name = name;
        this.position = new Position();
    }

    // 무작위 값을 기준으로 전진 또는 정지합니다.
    public void move() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN_NUMBER, RANDOM_MAX_NUMBER);
        moveForward(randomNumber);
    }

    private void moveForward(int number) {
        if (number >= MOVE_THRESHOLD) {
            Position nextPosition = position.move();
            position = nextPosition;
        }
    }

    // View에 전달할 DTO(스냅샷)를 생성합니다.
    public CarDto toDto() {
        String nameValue = name.toString();
        int positionValue = position.getValue();
        return new CarDto(nameValue, positionValue);
    }

    public boolean isAtSamePosition(Position maxPosition) {
        return position.isSameAs(maxPosition);
    }

    public String getNameAsString() {
        return name.toString();
    }

    public Position getMaxPosition(Position currentMax) {
        return position.getGreater(currentMax);
    }
}
