package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String inputNames = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        String inputTry = Console.readLine();

        List<String> carNames = parseCarNames(inputNames);
        int tryCount = parseTryCount(inputTry);

        List<Car> cars = createCars(carNames);

        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++){
            raceOnce(cars);
            printCars(cars);
            System.out.println();
        }

        printWinners(cars);
        // TODO: 코드 리팩토링
    }

    private static List<String> parseCarNames(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
        String[] parts = input.split(",");
        List<String> names = new ArrayList<>();
        for (String p : parts) {
            String t = p.trim();
            if (t.isEmpty() || t.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다: " + t);
            }
            names.add(t);
        }
        return names;
    }

    private static int parseTryCount(String input) {
        try {
            int n = Integer.parseInt(input);
            if (n <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static List<Car> createCars(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String n : names) {
            cars.add(new Car(n));
        }
        return cars;
    }

    private static void raceOnce(List<Car> cars) {
        for(Car c : cars) {
            int r = Randoms.pickNumberInRange(0,9);
            if (r >= 4){
                c.move();
            }
        }
    }

    private static void printCars(List<Car> cars) {
        for (Car c : cars) {
            System.out.println(c.getName() + " : " + c.getPositionBar());
        }
    }

    private static void printWinners(List<Car> cars) {
        int max = findMaxPosition(cars);
        List<String> winners = new ArrayList<>();
        for (Car c :cars) {
            if (c.getPosition() == max) {
                winners.add(c.getName());
            }
        }
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private static int findMaxPosition(List<Car> cars) {
        int max = 0;
        for (Car c : cars) {
            if (c.getPosition() > max) {
                max = c.getPosition();
            }
        }
        return max;
    }

    private static class Car {
        private final String name;
        private int position = 0;

        public Car(String name) {
            this.name = name;
        }

        public void move() {
            position++;
        }

        public String getName() {
            return name;
        }

        public int getPosition() {
            return position;
        }

        public String getPositionBar() {
            return "-".repeat(position);
        }
    }
}
