package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.Application.Car;

public class Application {

    public static class Car {
        private final String name;
        private int position;

        private static final int FORWARD_THRESHOLD = 4;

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
            int randomNumber = Randoms.pickNumberInRange(0, 9);

            if (randomNumber >= FORWARD_THRESHOLD) {
                this.position++;
            }
        }
    }

    public static class CarNames {

        public static List<String> splitCarNames(String input) {

            return Arrays.asList(input.split(","));
        }

        public static void validateCarNames(List<String> names) {
            for (String name : names) {
                // 요구 사항: 이름은 5자 이하만 가능
                if (name.length() > 5) {
                    throw new IllegalArgumentException();
                }
            }
        }

        public static void main(String[] args) {
            System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
            String line = Console.readLine();

            System.out.println("시도할 횟수는 몇 회인가요?");
            String nLine = Console.readLine();
            int n;

            try { 
            n = Integer.parseInt(nLine);
            if (n <= 0) {
                throw new IllegalArgumentException();
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }

            List<String> carnames = CarNames.splitCarNames(line);

            CarNames.validateCarNames(carnames);
            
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

            int maxPosition = 0;
            for (Car car : cars) {
                int currentPosition = car.getPosition().length();
                if (currentPosition > maxPosition) {
                    maxPosition = currentPosition;
                }
            }

            List<String> winners = new ArrayList<>();
            for (Car car : cars) {
                if (car.getPosition().length() == maxPosition) {
                    winners.add(car.getName());
                }
            }

            System.out.println("최종 우승자 : " + String.join(", ", winners));
        }
    }
}
