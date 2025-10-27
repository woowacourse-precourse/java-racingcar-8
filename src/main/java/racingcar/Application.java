package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    static String[] cars;

    public static void main(String[] args) throws IllegalArgumentException {
        cars = getCars();
        int roundCount = getRoundCount();

        System.out.println("실행 결과");
        game(roundCount);
    }

    static String[] getCars () {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        validateInputNotEmpty(input);

        String[] cars = input.split(",");
        validateCarNames(cars);

        return cars;
    }

    private static void validateInputNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
    }

    private static void validateCarNames(String[] cars) {
        for (String car : cars) {
            if (car.trim().isEmpty()) {
                throw new IllegalArgumentException("입력된 자동차 이름 중 공백이 있습니다.");
            }
            if (car.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다. --> " + car);
            }
        }
    }

    static int getRoundCount () {
        System.out.println("시도할 횟수는 몇 회인가요?");
        int count = 0;

        try {
            count = Integer.parseInt(Console.readLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 양의 정수 값만 입력해주세요.");
        }

        validateRoundCount(count);

        return count;
    }

    private static void validateRoundCount(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상으로 입력해주세요.");
        }
    }

    static void game(int roundCount) {
        int[] positions = new int[cars.length];
        int leaderPosition = 0;

        for (int i = 0; i < roundCount; i++) {
            for (int j = 0; j < cars.length; j++) {
                positions[j] += move();
                leaderPosition = Math.max(leaderPosition, positions[j]);
            }
            printCurrentRound(positions);
            System.out.println();
        }
        printWinner(leaderPosition, positions);
    }

    static int move() {
        if (Randoms.pickNumberInRange(0, 9) >= 4) {
            return 1;
        } else {
            return 0;
        }
    }

    static void printCurrentRound(int[] positions) {
        for (int i = 0; i < positions.length; i++) {
            System.out.print(cars[i] + " : ");
            for (int j = 0; j < positions[i]; j++) {
                System.out.print("-");
            }
            System.out.println();
        }
    }

    static void printWinner(int leaderPosition,  int[] positions) {
        List<String> winners = new ArrayList<>();
        for (int i = 0; i < positions.length; i++) {
            if (positions[i] == leaderPosition) {
                winners.add(cars[i]);
            }
        }
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
