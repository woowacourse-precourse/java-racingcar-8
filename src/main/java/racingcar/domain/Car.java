package racingcar.domain;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;   // 자동차 이름 최대 개수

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

    // getter 메서드 추가하기
    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
