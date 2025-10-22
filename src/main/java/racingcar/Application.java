package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carsInput = Console.readLine();
        List<Car> cars = new ArrayList<>();
        for (String carName : carsInput.split(",")) {
            if (carName.length() >= 5) {
                throw new IllegalArgumentException();
            }
            cars.add(new Car(carName));
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        int reps = Integer.parseInt(Console.readLine());
        if (reps < 1) {
            throw new IllegalArgumentException();
        }

        System.out.println("실행 결과");
        for (int i = 0; i < reps; i++) {
            for (Car car : cars) {
                car.move();
                System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
            }
            System.out.println();
        }

        int longest = 0;
        for (Car car : cars) {
            int currentPosition = car.getPosition();
            if (longest < currentPosition) {
                longest = currentPosition;
            }
        }

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == longest) {
                winners.add(car.getName());
            }
        }

        System.out.println("최종 우승자 : " + String.join(",", winners));
    }
}
