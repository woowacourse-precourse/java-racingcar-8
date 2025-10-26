package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void moveCars() {
        for (Car car : cars) {
            if (car.canMove()) {
                car.move();
            }
        }
    }

    public void printCars() {
        for (Car car : cars) {
            System.out.println(car);
        }
        System.out.println();
    }

    public int getLongestDistance() {
        int longest = 0;
        for (Car car : cars) {
            int current = car.getPosition();
            if (longest < current) {
                longest = current;
            }
        }

        return longest;
    }

    public List<String> getWinners(int longest) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            int current = car.getPosition();
            if (current == longest) {
                winners.add(car.getName());
            }
        }

        return winners;
    }
}
