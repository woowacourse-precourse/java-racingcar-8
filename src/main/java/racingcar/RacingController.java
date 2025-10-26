package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class RacingController {
    private static final String INPUT_CARS_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRY_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    private static final String ROUND_HEADER = "실행 결과";

    private final RacingGame game = new RacingGame();

    public void run() {
        System.out.println(INPUT_CARS_PROMPT);
        String rawNames = Console.readLine();
        Cars cars = Cars.from(rawNames);

        System.out.println(INPUT_TRY_COUNT_PROMPT);
        String rawTryCount = Console.readLine();
        int tryCount = TryCount.parse(rawTryCount);

        System.out.println();
        System.out.println(ROUND_HEADER);

        for (int i = 0; i < tryCount; i++) {
            game.playOneRound(cars);
            printRound(cars);
        }

        printWinners(cars);
    }

    private void printRound(Cars cars) {
        for (Car car : cars.asList()) {
            System.out.println(car.render());
        }
        System.out.println();
    }

    private void printWinners(Cars cars) {
        String winners = cars.winnerNamesCsv();
        System.out.println("최종 우승자 : " + winners);
    }
}
