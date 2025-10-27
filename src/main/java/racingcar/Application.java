package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
            String nameLine = Console.readLine();
            List<String> names = NameParser.parseNames(nameLine);

            System.out.println("시도할 회수는 몇회인가요?");
            String attemptLine = Console.readLine();
            int attempts = AttemptParser.parseAttempts(attemptLine);

            // 준비
            List<Car> cars = new ArrayList<>();
            for (String n : names) cars.add(new Car(n));
            NumberGenerator gen = new RandomNumberGenerator();
            MovementRule rule = new DefaultMovementRule();
            RacingGame game = new RacingGame(cars, gen, rule);

            System.out.println();
            System.out.println("실행 결과");

            // 라운드 진행 + 매 라운드 결과 출력
            for (int i = 0; i < attempts; i++) {
                game.runOneRound();
                for (Car car : cars) {
                    System.out.println(ResultView.formatCarLine(car));
                }
                System.out.println();
            }

            // 최종 우승자 출력
            List<String> winners = Winners.find(cars);
            System.out.println(ResultView.formatWinners(winners.toArray(new String[0])));
        } catch (IllegalArgumentException e) {
            // 명세: 잘못된 입력 시 [ERROR]로 시작하는 메시지 출력 후 종료
            System.out.println(e.getMessage());
        } finally {
            Console.close();
        }
    }
}
