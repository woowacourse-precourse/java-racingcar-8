package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    // 자동차 이름과 현재 전진 거리를 저장하는 Car 객체를 생성한다.
    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    // 전진하는 조건은 0에서 9 사이에서 무작위 값을 구한 후 무작위 값이 4 이상일 경우이다.
    public void move() {
        // 0부터 9 사이의 무작위 정수를 생성한다.
        int randomNumber = Randoms.pickNumberInRange(0, 9);

        if (isMovable(randomNumber)) {
            position++;
        }
    }

    private boolean isMovable(int randomNumber) {
        return randomNumber >= 4;
    }

    // getter 메서드
    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
