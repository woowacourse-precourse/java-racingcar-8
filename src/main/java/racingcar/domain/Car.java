package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int THRESHOLD = 4;

    private final String name;
    private int position;

    // 생성자
    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    // 랜덤값 생성 후 전진여부 결정
    public void move() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
        if (randomNumber >= THRESHOLD) {
            this.position++;
        }
    }

    // 속성별 getter
    public String getName() {
        return this.name;
    }

    public int getPosition() {
        return this.position;
    }
}
