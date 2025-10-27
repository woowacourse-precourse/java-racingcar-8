package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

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
                if (name.length() > 5) {
                    throw new IllegalArgumentException();
                }
            }
        }
    
    public static class RaceExecutor {
        public static void runRace(List<Car> cars, int n) {
            System.out.println("\n실행 결과");
            for (int i = 0; i < n; i++) {
                moveAllCars(cars);
                printRoundResult(cars);
                System.out.println();
            }
        }

        private static void moveAllCars(List<Car> cars) {
            for (Car car : cars) {
                car.move();
            }
        }

        private static void printRoundResult(List<Car> cars) {
            for (Car car : cars) {
                System.out.printf("%s : %s\n", car.getName(), car.getPosition());
            }
        }
    }

    public static class RaceResultCalculator {
        public static void printWinners(List<Car> cars) {
            int maxPosition = findMaxPosition(cars);
            List<String> winners = findWinners(cars, maxPosition);
            
            System.out.println("최종 우승자 : " + String.join(", ", winners));
        }

        private static int findMaxPosition(List<Car> cars) {
            int maxPosition = 0;
            for (Car car : cars) {
                int currentPosition = car.getPosition().length();
                if (currentPosition > maxPosition) {
                    maxPosition = currentPosition;
                }
            }
            return maxPosition;
        }

        private static List<String> findWinners(List<Car> cars, int maxPosition) {
            List<String> winners = new ArrayList<>();
            for (Car car : cars) {
                if (car.getPosition().length() == maxPosition) {
                    winners.add(car.getName());
                }
            }
            return winners;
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

            RaceExecutor.runRace(cars, n);

            RaceResultCalculator.printWinners(cars);
        }
    }
}
