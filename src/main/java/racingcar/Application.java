package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Application {

    public static final String MSG_READ_CAR_NAMES = "경주하는 자동차 이름을 입력하세요 (,) 기준으로 구분합니다.";
    public static final String MSG_READ_ROUND_COUNT = " 시도할 횟수를 입력하세요.";

    public static final int MAX_NAME_LENGTH = 5;
    public static final int MIN_ROUND_COUNT = 1;
    private static final String ROUND_RESULT_FORMAT= " : ";

    private static final String MSG_FINAL_WINNER_PREFIX= "최종 우승자 : ";
    private static final String WINNER_DELIMETER = ", ";
    // 자동차의 이름과 위치 그리고 전진 행위
    static class Car {
        public static final int MOVE_THRESHOLD = 4;
        public static final int MAX_RANDOM_VALUE = 9;
        public static final int MIN_RANDOM_VALUE = 0;
        private static final String POSITION_MARKER = "-";

        private final String name;
        private int position = 0;

        public Car(String name) {
            this.name = name;
        }

        // 자동차의 전진
        public void move() {
            int randomNumber = Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
            if (isMovable(randomNumber)) {
                this.position++;
            }
    }
    // 자동차의 전진 조건
        private boolean isMovable(int randomNumber) {
            return randomNumber >= MOVE_THRESHOLD;
        }

        public String getName() {
            return name;
        }

        public int getPosition() {
            return position;
        }

        public String getPositionString() {
            return POSITION_MARKER.repeat(this.position);
        }
}
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String[] carNames = readCarNames();
        validateCarNames(carNames);
        int roundCount = readRoundCount();

        List<Car> cars = createCarsFromNames(carNames);
        runRounds(cars, roundCount);

        List<String> winners = findWinners(cars);
        printFinalWinners(winners);
    }

    private static String[] readCarNames() {
        System.out.println(MSG_READ_CAR_NAMES);
        String input = Console.readLine();
        String[] names = input.split(",");

        if (names.length == 0 || names.length == 1 && names[0].trim().isEmpty()) {
            throw new IllegalArgumentException(MSG_READ_CAR_NAMES);
        }
        return names;
    }
    private static int readRoundCount() {
        System.out.println(MSG_READ_ROUND_COUNT);
        String input = Console.readLine();
        validateRoundCountIsNumeric(input);
        int roundCount = Integer.parseInt(input);
        validateRoundCountRange(roundCount);
        return roundCount;
    }

    private static void validateCarNames(String[] carNames) {
        for (String name : carNames) {
            validateSingleCarName(name.trim());        }
    }
    private static void validateSingleCarName(String name) {
        if (name.isEmpty() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
        }
    }

    private static void validateRoundCountIsNumeric(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
    private static void validateRoundCountRange(int roundCount) {
        if (roundCount < MIN_ROUND_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
    private static List<Car> createCarsFromNames(String[] carNames) {
        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    // 경주를 진행하고 결과를 출력
    private static void runRounds(List<Car> cars, int roundCount) {
        System.out.println("\n실행 결과");
        for (int i = 0; i < roundCount; i++) {
            runSingleRound(cars);
            printRoundResult(cars);
        }
    }

    // 한 라운드 진행
    private static void runSingleRound(List<Car> cars) {
        for (Car car : cars) {
            car.move();
        }
    }

    // 라운드 결과 출력
    private static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + ROUND_RESULT_FORMAT + car.getPositionString());
        }
        System.out.println();
    }

    // 최종 우승 자동차
    private static List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);    // 최대 위치 찾기

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    // 가장 멀린 간 자동차의 위치
    private static int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            maxPosition = Math.max(maxPosition, car.getPosition());
        }
        return maxPosition;
    }

    // 최종 우승한 자동차의 이름
    private static void printFinalWinners(List<String> winnerNames) {
        String winners = String.join(WINNER_DELIMETER, winnerNames);
        System.out.println(MSG_FINAL_WINNER_PREFIX + winners);
    }
}