package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;   // 자동차 이름 최대 개수
    private static final int MOVE_BOUNDARY = 4;    // 전진 가능한 경계값
    private static final int RANDOM_MIN = 0;  // 랜덤의 시작점
    private static final int RANDOM_MAX = 9;  // 랜덤의 끝점


    private final String name;
    private int position;

    public Car(String name) {
        validateName(name);
        this.name = name.trim();
        this.position = 0;
    }

    /**
     * 자동차 이름 유효성 검사
     */
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("잘못된 입력입니다. 자동차 이름을 적어주세요.");
        }
        if (name.trim().length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("5자 이상의 자동차 이름을 입력해주세요.");
        }
    }

    /**
     * 무작위 값에 따라 자동차를 전진시키기
     * -> 4이상일 때만
     */
    public void move() {
        int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
        if (randomNumber >= MOVE_BOUNDARY) {
            this.position++;
        }
    }

    // getter 메서드 추가하기
    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
