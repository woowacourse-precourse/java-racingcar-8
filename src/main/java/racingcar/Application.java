package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    private static final List<Car> cars = new ArrayList<>();
    private static final List<Car> winners = new ArrayList<>();

    private static void winner() {
        int max = cars.stream().mapToInt(Car::getDistance).max().orElse(0);

        for (Car car : cars) {
            if (max == car.getDistance()) {
                winners.add(car);
            }
        }
    }

    private static void printWinner() {
        String winnerNames = String.join(", ", winners.stream().map(Car::getName).toList());
        System.out.println("최종 우승자 : " + winnerNames);
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        inputCarNames();

        int count = inputCount();
        System.out.println("실행 결과");

        racing(count);

        winner();

        printWinner();

        Console.close();
    }

    private static void nameValidation(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("잘못된 자동차 이름입니다.");
        }
    }

    private static void nameLengthValidation(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름이 5자를 초과하였습니다.");
        }
    }

    private static void inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNames = Console.readLine();

        nameValidation(carNames);

        for (String name : carNames.split(",")) {
            String carName = name.trim();

            nameLengthValidation(carName);

            cars.add(new Car(carName));
        }
    }

    private static void countValidation(String number) {
        if (!number.matches("\\d+")) {
            throw new IllegalArgumentException("잘못된 횟수를 입력하였습니다.");
        }
    }

    private static int inputCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String number = Console.readLine();

        countValidation(number);

        return Integer.parseInt(number);
    }

    private static void move(int index) {
        Car racingCar = cars.get(index);
        int condition = Randoms.pickNumberInRange(0, 9);

        if (condition >= 4) {
            racingCar.forward();
        }
        System.out.println(racingCar);
    }

    private static void racing(int count) {
        int i = 0, j = 0;

        while (i < count) {
            move(j);

            j++;
            if (j == cars.size()) {
                j = 0;
                i++;
                System.out.println();
            }
        }
    }

}
