package racingcar;

public class Car {
    private static final int MOVE_THRESHOLD = 4; // 전진 조건

    private final String name;
    private int position = 0;

    public Car(String name) {
        // 기능 요구 사항: 자동차 이름은 5자 이하만 가능하다.
        // 이 검증 로직은 다음 단계(커밋 2)에서 Validator로 분리하여 처리합니다.
        // 지금은 Car 객체 생성에 집중합니다.
        this.name = name;
    }

    /**
     * 무작위 숫자를 받아 전진할지 멈출지 결정합니다.
     *
     * @param randomNumber 0에서 9 사이의 무작위 숫자
     */
    public void move(int randomNumber) {
        if (randomNumber >= MOVE_THRESHOLD) {
            this.position++;
        }
    }

    // View에서 현재 상태를 출력하기 위해 Getter가 필요합니다.
    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}

