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

    public void move() {
        // 전진시키기
        if (4 <= generateRandomNumber()) {
            this.dist++;
        }
    }

    public boolean hasSameDistComparedTo(Car c) {
        return this.dist == c.dist;
    }

    public void printMovedDist() {
        System.out.print(name + " : " + "-".repeat(dist));
    }

    private int generateRandomNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }

    @Override
    public int compareTo(Car c) {
        return this.dist - c.dist;
    }
}
