package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MOVE_THRESHOLD = 4;
    private static final int MIN_RANDOM_NUM = 0;
    private static final int MAX_RANDOM_NUM = 9;


    public static void main(String[] args) {
        runGame();
    }

    private static void runGame() {
        List<Car> cars = setupCars();
        int tryCount = setupTryCount();
        runRounds(cars, tryCount);
        finishGame(cars);
    }


    private static List<Car> setupCars() {
        String carNamesInput = readCarNames();
        validateCarNames(carNamesInput);
        return createCars(carNamesInput);
    }

    private static int setupTryCount() {
        String tryCountInput = readTryCount();
        return validateTryCount(tryCountInput);
    }

    private static List<Car> createCars(String carNamesInput) {
        List<Car> carList = new ArrayList<>();
        String[] names = carNamesInput.split(",");

        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    private static void runRounds(List<Car> cars, int tryCount) {
        printExecutionStart();

        // Indent Depth 1
        for (int i = 0; i < tryCount; i++) {
            runSingleRound(cars);
            printRoundResult(cars);
        }
    }

    /* 단일 라운드를 실행합니다. (모든 차가 한 번씩 이동 시도)*/
    private static void runSingleRound(List<Car> cars) {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(MIN_RANDOM_NUM, MAX_RANDOM_NUM);
            car.move(randomNumber);
        }
    }


    /**
     * 게임을 종료하고 우승자를 출력합니다.
     */
    private static void finishGame(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        List<String> winnerNames = findWinnerNames(cars, maxPosition);
        printWinners(winnerNames);
    }

    /**
     * 가장 멀리 간 자동차의 위치를 찾습니다.
     */
    private static int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    /**
     * 최대 위치와 동일한 모든 자동차(우승자)의 이름을 찾습니다.
     */
    private static List<String> findWinnerNames(List<Car> cars, int maxPosition) {
        List<String> winnerNames = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winnerNames.add(car.getName());
            }
        }
        return winnerNames;
    }


    private static String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    private static String readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }

    private static void printExecutionStart() {
        System.out.println("\n실행 결과");
    }

    private static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(getCarStatusString(car));
        }
        System.out.println(); // 라운드 구분을 위한 빈 줄
    }

    private static String getCarStatusString(Car car) {
        StringBuilder sb = new StringBuilder();
        sb.append(car.getName()).append(" : ");

        for (int i = 0; i < car.getPosition(); i++) {
            sb.append("-");
        }
        return sb.toString();
    }

    private static void printWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }


    private static void validateCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        String[] names = input.split(",");
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름이 올바르게 입력되지 않았습니다.");
        }

        for (String name : names) {
            validateSingleCarName(name.trim());
        }
    }

    private static void validateSingleCarName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("이름이 공백일 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다. (위반: " + name + ")");
        }
    }

    private static int validateTryCount(String input) {
        int count;
        try {
            count = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.", e);
        }

        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return count;
    }

    /**
     * 자동차의 이름과 현재 위치를 저장하는 객체입니다.
     */
    private static class Car {

        private final String name;
        private int position;

        public Car(String name) {
            this.name = name;
            this.position = 0;
        }

        /**
         * 무작위 값이 4 이상일 경우 자동차를 전진시킵니다.
         */
        public void move(int randomNumber) {
            if (randomNumber >= MOVE_THRESHOLD) {
                this.position++;
            }
        }

        public String getName() {
            return name;
        }

        public int getPosition() {
            return position;
        }
    }
}