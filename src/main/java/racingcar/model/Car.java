package racingcar.model;

/*
* 자동차 객체를 나타내는 클래스
* - 이름, 현재 위치를 상태로 가짐
* - move()를 통해 이동하며, 전진 여부는 외부 전략(MoveStrategy)에 의해 결정
* */
public class Car {
    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move() {
        position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
