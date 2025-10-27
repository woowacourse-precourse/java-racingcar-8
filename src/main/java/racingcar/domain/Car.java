package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car implements Comparable<Car> {
    private String name;
    private int totalDistance = 0;

    public Car (String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getTotalDistance() {
        return totalDistance;
    }

    public void move() {
        totalDistance++;
    }

    public void stop() {

    }

    public void chooseAction() {
        int randomNum = Randoms.pickNumberInRange(0, 9);
        if (randomNum >= 4) {
            move();
        } else {
            stop();
        }
    }

    @Override
    public int compareTo(Car c) {
        return Integer.compare(this.totalDistance, c.totalDistance);
    }
}