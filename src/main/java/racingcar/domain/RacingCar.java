package racingcar.domain;

/**
 * 자동차 클래스
 */
public final class RacingCar {

    private static final int INITIAL_POSITION = 0;

    private final String name;
    private int position;

    public RacingCar(String name) {
        this.name = name;
        this.position = INITIAL_POSITION;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        position++;
    }
}
