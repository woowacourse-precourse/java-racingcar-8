package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name;        // 자동차 이름
    private int position;             // 자동차의 현재 위치

    public Car(String name, int position) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 null이거나 빈 문자열일 수 없습니다.");
        }
        if (position < 0) {
            throw new IllegalArgumentException("자동차 위치는 음수일 수 없습니다.");
        }
        this.name = name.trim();
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    // 전진 여부를 결정하는 메서드 (0~9 랜덤값, 4 이상일 때 전진)
    public void move() {
        int forwardCount = Randoms.pickNumberInRange(0, 9);
        if (forwardCount >= 4) {
            position++;
        }
    }

    // 현재 상태를 출력하는 메서드
    public String status() {
        String name = getName();
        String position = "-".repeat(getPosition());

        return name + " : " + position;
    }
}
