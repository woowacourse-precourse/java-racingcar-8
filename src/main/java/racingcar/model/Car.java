package racingcar.model;

public class Car {

    private static final int INITIAL_DISTANCE = 0;
    private static final int MOVE_STEP = 1;
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int distance = INITIAL_DISTANCE;

    private Car(String name) {
        this.name = name;
    }

    public static Car create(String name) {
        return new Car(name);
    }

    public void attemptMove(int randomNumber) {
        if (canMove(randomNumber)) {
            moveForward();
        }
    }

    public String getName() {
        return name;
    }

    public int getDistance() {
        return distance;
    }

    private boolean canMove(int randomNumber) {
        if (randomNumber < GameConstants.MIN_RANDOM || randomNumber > GameConstants.MAX_RANDOM) {
            throw new IllegalArgumentException(
                    "난수는 " + GameConstants.MIN_RANDOM + " 이상 " + GameConstants.MAX_RANDOM + " 이하여야 합니다."
            );
        }
        return randomNumber >= MOVE_THRESHOLD;
    }

    private void moveForward() {
        this.distance += MOVE_STEP;
    }
}
