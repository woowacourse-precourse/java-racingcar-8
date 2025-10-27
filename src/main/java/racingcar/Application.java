package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void validateName(String name) {
        if (name.length() < 1 || name.length() > 5) {
            throw new IllegalArgumentException("이름은 1자 이상, 5자 이하여야 합니다.");
        }
    }

    public static List<String> validateCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        String[] names = input.split(",");
        List<String> carNames = new ArrayList<>();

        for (String name : names) {
            validateName(name);
            carNames.add(name);
        }

        return carNames;
    }

    public static int validateCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("이동 횟수를 입력해주세요.");
        }

        try {
            int count = Integer.parseInt(input.trim());

            if (count < 0) {
                throw new IllegalArgumentException("이동 횟수는 음수일 수 없습니다.");
            }

            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("이동 횟수는 숫자여야 합니다.");
        }
    }

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();
        List<String> carNames = validateCarNames(carNamesInput);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String countInput = Console.readLine();
        int count = validateCount(countInput);

        Game game = new Game(carNames);
        game.play(count);

        List<String> winners = game.getWinners();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}

class Game {
    private static final int MIN_MOVE = 0;
    private static final int MAX_MOVE = 9;

    private final List<Car> cars;

    public Game(List<String> carNames) {
        this.cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
    }

    public void play(int count) {
        System.out.println("\n실행 결과");

        for (int round = 0; round < count; round++) {
            for (Car car : cars) {
                int randomValue = Randoms.pickNumberInRange(MIN_MOVE, MAX_MOVE);
                car.move(randomValue);
            }

            for (Car car : cars) {
                System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
            }
            System.out.println();
        }
    }

    public List<String> getWinners() {
        int maxPosition = 0;
        List<String> winners = new ArrayList<>();

        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
                winners.clear();
                winners.add(car.getName());
            } else if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        return winners;
    }
}

class Car {
    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int randomValue) {
        if (randomValue >= 4) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}