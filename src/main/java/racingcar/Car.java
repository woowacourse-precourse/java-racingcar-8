package racingcar;

public class Car {
    private final String name;
    private int position;

    /**
     * 자동차를 생성한다.
     *
     * @param name 자동차 이름
     */
    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    /**
     * 자동차를 전진시킨다.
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