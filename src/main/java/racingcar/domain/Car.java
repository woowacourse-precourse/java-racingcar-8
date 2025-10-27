package racingcar.domain;

/**
 * 경주에 참여하는 자동차를 나타내는 클래스.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    /**
     * 자동차를 한 칸 전진시킨다.
     */
    public void move() {
        position++;
    }

    /**
     * 자동차의 이름을 반환한다.
     *
     * @return 자동차 이름
     */
    public String getName() {
        return name;
    }

    /**
     * 자동차의 현재 위치를 반환한다.
     *
     * @return 현재 위치
     */
    public int getPosition() {
        return position;
    }
}
