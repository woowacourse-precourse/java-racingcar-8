package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car implements Comparable<Car> {

    private String name;
    private int dist;

    public Car(String name, int dist) {
        this.name = name;
        this.dist = dist;
    }

    public String getName() {
        return this.name;
    }

    public int getDist() {
        return this.dist;
    }

    public void move() {
        // 전진시키기
        if (4 <= generateRandomNumber()) {
            this.dist++;
        }
    }

    private int generateRandomNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }

    @Override
    public int compareTo(Car c) {
        return c.dist - this.dist;
    }
}
