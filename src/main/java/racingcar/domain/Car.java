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

    // 값이 4 이상이면 전진합니다.
    private void moveForward(int number) {
        if (number >= MOVE_THRESHOLD) {
            this.position = this.position.move();
        }
    }

    // View에 전달할 DTO(스냅샷)를 생성합니다.
    public CarDto toDto() {
        return new CarDto(this.name.toString(), this.position.getValue());
    }

    // 우승자 비교를 위해 현재 위치가 동일한지 확인하는 메서드
    public boolean isAtSamePosition(Position maxPosition) {
        return this.position.isSameAs(maxPosition);
    }

    public String getNameAsString() {
        return this.name.toString();
    }

    // 최대 위치를 찾기 위해 현재 차의 위치와 비교합니다.
    public Position getMaxPosition(Position currentMax) {
        return this.position.getGreater(currentMax);
    }
}
