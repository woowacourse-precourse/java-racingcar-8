package racingcar.domain;

public class Car {
//    만들어야할 기능
//    1. 자동차의 이름의 값 유효성 검사
//    2. 자동차의 위치 관리(전진하라면 +1)
//    3. 이동 로직(전달 받은 값에 따라서 이동)
//    4. 조회(이름, 현재 위치 주기)
    private static final int MAX_NAME_LENGTH = 5;

    private final String name;
    private int position = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하이어야 합니다.");
        }
    }

    public void move(boolean canMove) {
        if (canMove) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

}
