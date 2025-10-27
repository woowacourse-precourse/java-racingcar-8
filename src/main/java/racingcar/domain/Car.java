package racingcar.domain;

public class Car {
    private final String name; // 자동차 이름
    private int position = 0;  // 현재 위치 (초기값 0)

    public Car(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}