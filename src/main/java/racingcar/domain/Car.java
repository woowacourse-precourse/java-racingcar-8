package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.util.Validator;

public class Car {
    private static final int MOVE_THRESHOLD = 4;
    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    private final String name;
    private int position;

    public Car(String name) {
        Validator.validateCarNameLength(name); // 이름 생성 시 5자 이하 검증
        this.name = name;
        this.position = 0;
    }

    // 자동차가 스스로 움직일지 판단합니다.
    public void attemptMove() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
        if (randomNumber >= MOVE_THRESHOLD) {
            this.position++;
        }
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}