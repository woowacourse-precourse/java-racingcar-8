package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private static final int MOVE_THRESHOLD = 4;
    private static final int MAX_NAME_LENGTH = 5;
    private static final int RANDOM_MIN_NUMBER = 0;
    private static final int RANDOM_MAX_NUMBER = 9;

    private static final String NAME_LENGTH_ERROR_MESSAGE = "자동차 이름은 5자 이하만 가능합니다.";
    private static final String NAME_BLANK_ERROR_MESSAGE = "자동차 이름은 공백일 수 없습니다.";

    private final String name;
    private int position = 0;

    public Car(String name) {
        validateNameLength(name);
        this.name = name;
    }

    // 자동차 이름이 5자 이하인지 검증합니다.
    private void validateNameLength(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(NAME_BLANK_ERROR_MESSAGE);
        }
        if (name.trim().length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(NAME_LENGTH_ERROR_MESSAGE);
        }
    }

    // 무작위 값을 기준으로 전진 또는 정지합니다.
    public void move() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN_NUMBER, RANDOM_MAX_NUMBER);
        moveForward(randomNumber);
    }

    // 값이 4 이상이면 전진합니다.
    private void moveForward(int number) {
        if (number >= MOVE_THRESHOLD) {
            this.position++;
        }
    }

    // 우승자 비교를 위해 현재 위치가 동일한지 확인하는 메서드
    public boolean isAtSamePosition(int position) {
        return this.position == position;
    }

    // --- Getter 메서드 ---

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
