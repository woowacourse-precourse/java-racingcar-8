package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();
        List<String> carNames = parseNames(carNamesInput);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int tryCount = parseTryNumber(Console.readLine());

        List<Car> cars = createCar(carNames);
        playRacing(cars, tryCount);
    }

    static void playRacing(List<Car> cars, int tryCount) {
        MovableChecker checker = new RandomMovableChecker();

        System.out.println("실행 결과");
        for (int i = 0; i < tryCount; i++) {
            cars.forEach(car -> car.moveCar(checker));
            printRoundResult(cars);
            System.out.println();
        }

        findWinners(cars);
    }

    static void findWinners(List<Car> cars) {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<String> winners = cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();

        printWinners(winners);
    }

    static void printWinners(List<String> winners) {
        String result = String.join(", ", winners);
        System.out.print("최종 우승자 : " + result);
    }

    static void printRoundResult(List<Car> cars) {
        cars.forEach(car ->
                System.out.println(car.getName() + " : " + car.getTrack())
        );
    }

    static List<Car> createCar(List<String> carNames) {
        return carNames.stream()
                .map(Car::new)
                .toList();
    }

    static int parseTryNumber(String tryNumberInput) {
        if (tryNumberInput == null || tryNumberInput.isBlank()) {
            throw new IllegalArgumentException("시도할 숫자를 입력해야 합니다.");
        }

        int tryCount;
        try {
            tryCount = Integer.parseInt(tryNumberInput);
            if (tryCount <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        return tryCount;
    }

    static List<String> parseNames(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        // split(",", -1) → 맨 끝의 빈 문자열도 감지
        List<String> carNames = Arrays.stream(input.split(",", -1))
                .map(String::trim)
                .toList();

        boolean hasEmpty = carNames.stream().anyMatch(String::isBlank);
        if (hasEmpty) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }

        // 이름 길이 1~5자 (공백 포함)
        boolean invalidLength = carNames.stream().anyMatch(n -> n.length() < 1 || n.length() > 5);
        if (invalidLength) {
            throw new IllegalArgumentException("자동차 이름은 공백 포함 1~5자여야 합니다.");
        }

        // 이름은 영어, 숫자, 공백만 가능
        boolean invalidChar = carNames.stream().anyMatch(n -> !n.matches("[0-9a-zA-Z ]+"));
        if (invalidChar) {
            throw new IllegalArgumentException("자동차 이름은 영어와 숫자, 그 사이 공백만 사용할 수 있습니다.");
        }

        return carNames;
    }
}