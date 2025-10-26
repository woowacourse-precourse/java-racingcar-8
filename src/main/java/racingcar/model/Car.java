package racingcar.model;

/**
 * 단일 자동차를 관리하는 클래스입니다.
 */
public class Car {
    private final String name;
    private int distance;

    /**
     * 멤버 변수를 초기화합니다.
     * 이름은 파싱된 문자열로, 주행거리는 0으로 초기화합니다.
     *
     * @param name 파싱된 문자열
     * @throws IllegalArgumentException 이름이 5글자를 초과하거나, 공백인 경우 발생합니다.
     */
    public Car(String name) {
        validate(name);
        this.name = name;
        this.distance = 0;
    }

    public String getName() {
        return name;
    }

    private void validate(String name) {
        if (name.length() > 5 || name.isEmpty()) {
            throw new IllegalArgumentException("이름은 1~5자까지");
        }
    }

    /**
     * 자동차의 전진/멈춤을 제어합니다.
     *
     * @param numberGenerator 0~9사이 랜덤한 숫자를 입력할 객체
     */
    public void moveOrPause(NumberGenerator numberGenerator) {
        int number = numberGenerator.pickNumber();
        if (number >= 4) {
            distance++;
        }
    }

    public int getDistance() {
        return distance;
    }
}
