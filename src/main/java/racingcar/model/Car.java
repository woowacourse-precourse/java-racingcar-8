package racingcar.model;

public class Car {

    private final String name;
    private int forwardCount;

    public Car(String name) {
        this.name = name;
    }

    public void move(int number) {
        if (number >= 4) {
            forwardCount++;
        }
    }

    //테스트 전용 생성자
    public Car(String name, int forwardCount) {
        this.name = name;
        this.forwardCount = forwardCount;
    }

    public int getForwardCount() {
        return forwardCount;
    }

    public String getName() {
        return name;
    }
}
