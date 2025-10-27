package racingcar.domain.model;

/**
 * 자동차 경주에 참가하는 자동차를 나타내는 클래스.
 */
public class Car {
    private String name;
    private int position;

    private Car() {}

    private Car(String name) {
        this.name = name;
        this.position = 0;
    }

    /**
     * 자동차 이름을 반환한다.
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

    /**
     * 주어진 이름으로 새로운 자동차를 생성한다.
     *
     * @param name 자동차 이름
     * @return 생성된 자동차 인스턴스
     */
    public static Car create(String name) {
        return new Car(name);
    }

    /**
     * 자동차를 한 칸 전진시킨다.
     */
    public void move() {
        this.position += 1;
    }
}
