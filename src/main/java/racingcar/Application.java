package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
            String carNameInput = Console.readLine();
            List<String> carNames = InputParser.parseCarNames(carNameInput);
            Cars cars = Cars.from(carNames);

            System.out.println("시도할 횟수는 몇 회인가요?");
            String attemptsInput = Console.readLine();
            int num = Integer.parseInt(attemptsInput);
            Attempts attempts = new Attempts(num);

            RacingGame racingGame = new RacingGame(cars, attempts);

            System.out.println("\n실행 결과");

            RandomMoveCondition moveCondition = new RandomMoveCondition();
            for (int i = 0; i < attempts.getValue(); i++) {
                racingGame.playRound(moveCondition);
                printRoundResult(cars);
            }

            List<String> winners = racingGame.getWinners();
            System.out.println("최종 우승자 : " + String.join(", ", winners));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static void printRoundResult(Cars cars) {
        List<String> carNames = cars.getCarNames();
        List<Integer> positions = cars.getPositions();

        for (int i = 0; i < carNames.size(); i++) {
            String name = carNames.get(i);
            int position = positions.get(i);
            System.out.println(name + " : " + "-".repeat(position));
        }
        System.out.println();
    }
}
