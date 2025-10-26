package racingcar;

public class Car {

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
    }

    public String getName() { // 테스트에서만 사용
        return name;
    }

    public int getPosition() { // 테스트에서만 사용
        return position;
    }

    public void moveIfPossible(int randomNumber) {
        if (randomNumber >= 4) {
            position++;
        }
    }
}
