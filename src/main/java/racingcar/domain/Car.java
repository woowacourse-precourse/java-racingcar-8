package racingcar.domain;

public class Car {

    private final String name;

    public Car(String name) {
        if (name.isEmpty() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하이어야 합니다.");
        }
        this.name = name;
    }

}
