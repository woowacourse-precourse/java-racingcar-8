package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        try {
            // 입력 처리
            InputReader inputReader = new InputReader();
            String carNames = inputReader.inputCarNames();
            int raceCount = inputReader.inputIntervalCount();

            // 경주 객체 생성
            RacingManager manager = new RacingManager(carNames);
            OutputWriter writer = new OutputWriter();

            // 실행
            System.out.println("\n실행 결과");
            manager.startRace(raceCount, writer); // RacingManager가 경주 흐름을 제어

            // 우승자 판별
            FinalWinner winnerCalculator = new FinalWinner();
            List<String> winnerNames = winnerCalculator.getWinners(manager.getCars());

            // 결과 출력
            writer.printFinalWinners(winnerNames);

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e;

        } finally {
            Console.close();
        }
    }
}