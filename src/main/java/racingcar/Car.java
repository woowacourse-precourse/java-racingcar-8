package racingcar;

public class Car {
    private static final int MOVING_FORWARD_THRESHOLD = 4; // 전진 조건

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    /**
     * 무작위 값을 받아 4 이상이면 전진, 3 이하면 정지한다.
     * @param randomNumber 0에서 9 사이의 무작위 값
     */
    public void tryMove(int randomNumber) {
        if (randomNumber >= MOVING_FORWARD_THRESHOLD) {
            this.position++;
        }
    }
}