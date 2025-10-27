package racingcar;

import java.util.Scanner;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Application {

    public static class Car {
        private final String name;
        private int position;

        private static final int FORWARD_THRESHOLD = 4;
        private static final int MAX_RANDOM_VALUE = 10;
        private static final Random RANDOM_GENERATOR = new Random();

        public Car(String name) {
            this.name = name;
            this.position = 0;
        }

        public String getName() {
            return name;
        }

        public String getPosition() {
            return "-".repeat(position);
        }

        public void move() {
            int randomNumber = RANDOM_GENERATOR.nextInt(MAX_RANDOM_VALUE);

            if (randomNumber >= FORWARD_THRESHOLD) {
                this.position++;
            }
        }
    }

    public static class CarNames {

        public static List<String> splitCarNames(String input) {

            return Arrays.asList(input.split(","));
        }
    }

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        int n = sc.nextInt();

        List<String> carnames = CarNames.splitCarNames(line);
        List<Car> cars = new ArrayList<>();
        for (String name : carnames) {
            cars.add(new Car(name));
        }

        System.out.println();
        System.out.println("실행 결과");
        
        for (int i = 0; i < n; i++) {
            for (Car car : cars) {
                car.move(); 
            }
            for (Car car : cars) {
                System.out.printf("%s : %s\n", car.getName(), car.getPosition());
            }
            System.out.println();
        }
        sc.close();
    }
}
