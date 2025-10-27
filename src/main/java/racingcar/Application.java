package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            // 입력
            List<Car> cars = InputView.readCars();
            int attempts = InputView.readAttempts();

            System.out.println();
            System.out.println("실행 결과");

            // 게임 초기화
            MovePolicy policy = new DefaultMovePolicy();
            NumberGenerator generator = new MissionUtilsGenerator();
            RacingGame game = new RacingGame(cars, policy, generator);

            // 시도 횟수만큼 진행
            for (int i = 0; i < attempts; i++) {
                game.step();
                OutputView.printRound(cars);
            }

            // 우승자 계산 및 출력
            List<String> winners = Winners.of(cars);
            OutputView.printWinners(winners);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}