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
        validateInputNotEmpty(input, "자동차 이름이 입력되지 않았습니다.");
        String[] names = input.split(",");
        return createCarNamesList(names);
    }

    private static void validateInputNotEmpty(String input, String errorMessage) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static List<String> createCarNamesList(String[] names) {
        List<String> carNames = new ArrayList<>();
        for (String name : names) {
            validateName(name);
            carNames.add(name);
        }
        return carNames;
    }

    public static int validateCount(String input) {
        validateInputNotEmpty(input, "이동 횟수를 입력해주세요.");
        return parsePositiveInteger(input);
    }

    private static int parsePositiveInteger(String input) {
        try {
            int count = Integer.parseInt(input.trim());
            validatePositiveNumber(count);
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("이동 횟수는 숫자여야 합니다.");
        }
    }

    private static void validatePositiveNumber(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("이동 횟수는 음수일 수 없습니다.");
        }
    }

    public static void main(String[] args) {
        List<String> carNames = readCarNames();
        int count = readAttemptCount();

        Game game = new Game(carNames);
        game.play(count);

        printWinners(game.getWinners());
    }

    private static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();
        return validateCarNames(carNamesInput);
    }

    private static int readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String countInput = Console.readLine();
        return validateCount(countInput);
    }

    private static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}

class Game {
    private static final int MIN_MOVE = 0;
    private static final int MAX_MOVE = 9;
    private static final int MOVE_THRESHOLD = 4;

    private final List<Car> cars;

    public Game(List<String> carNames) {
        this.cars = createCars(carNames);
    }

    private List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
        return cars;
    }

    public void play(int count) {
        System.out.println("\n실행 결과");
        for (int round = 0; round < count; round++) {
            playOneRound();
        }
    }

    private void playOneRound() {
        moveCars();
        printRoundResult();
    }

    private void moveCars() {
        for (Car car : cars) {
            int randomValue = Randoms.pickNumberInRange(MIN_MOVE, MAX_MOVE);
            car.move(randomValue, MOVE_THRESHOLD);
        }
    }

    private void printRoundResult() {
        for (Car car : cars) {
            printCarStatus(car);
        }
        System.out.println();
    }

    private void printCarStatus(Car car) {
        System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
    }

    public List<String> getWinners() {
        int maxPosition = 0;
        List<String> winners = new ArrayList<>();

        for (Car car : cars) {
            maxPosition = updateWinners(car, maxPosition, winners);
        }

        return winners;
    }

    private int updateWinners(Car car, int maxPosition, List<String> winners) {
        if (car.getPosition() > maxPosition) {
            return updateMaxPosition(car, winners);
        }
        if (car.getPosition() == maxPosition) {
            winners.add(car.getName());
        }
        return maxPosition;
    }

    private int updateMaxPosition(Car car, List<String> winners) {
        winners.clear();
        winners.add(car.getName());
        return car.getPosition();
    }
}

class Car {
    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(int randomValue, int threshold) {
        if (randomValue >= threshold) {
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