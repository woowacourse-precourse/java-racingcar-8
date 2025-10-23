package racingcar;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        Car car1 = new Car();
        Car car2 = new Car();

        Cars cars = new Cars(List.of(car1, car2));

        int rounds = 10;

        for (int i = 0; i < rounds; i++) {
            boolean canMove = (i % 2 == 0); //테스트용: 짝수 턴만 이동

            System.out.println("Round " + (i + 1) + " | canMove = " + canMove);

            // Cars 전체 전진 or 멈춤
            cars.raceOnce(canMove);

            for (Car car : cars.list()) {
                System.out.println("position: " + car.position());
            }
            System.out.println();
        }
    }
}
