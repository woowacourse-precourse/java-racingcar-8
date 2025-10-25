package racingcar;

public class Car {

    private final String name;

    public Car(String name) {
        this.name = name;
    }

    public String getName() { // 테스트에서만 사용
        return name;
    }
}
