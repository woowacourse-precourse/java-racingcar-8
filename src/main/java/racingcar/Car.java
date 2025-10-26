package racingcar;

public class Car {
    private final String name;
    private int position;

    // 1회 전진 거리
    private static final int MOVEMENT_DISTANCE = 1;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }


    // 자동차의 전진 여부
    public void move(MoveOrNot mover) {
        if (mover.isMovable()) {
            this.position += MOVEMENT_DISTANCE;
        }
    }


    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}