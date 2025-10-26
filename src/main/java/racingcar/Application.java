package racingcar;

import racingcar.domain.Car;
import racingcar.service.CarRacingService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        CarRacingService carRacingService = new CarRacingService();

        List<Car> cars = new ArrayList<Car>();

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] names = input.split(",");
        for (String name : names) {
            cars.add(new Car(name.trim()));
        }

        System.out.println("시도할 회수는 몇회인가요?");
        int n = sc.nextInt();

//        carRacingService.run(cars, n);
    }
}
