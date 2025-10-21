package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            List<String> carNames = getCarNames();
            int raceCount = getRaceCount();
            
            RacingGame game = new RacingGame(carNames);
            playGameWithOutput(game, raceCount);
            
            List<String> winners = game.findWinners();
            OutputView.printWinners(winners);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static List<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return InputValidator.validateAndParseCarNames(input);
    }
    
    private static int getRaceCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return InputValidator.validateRaceCount(input);
    }
    
    private static void playGameWithOutput(RacingGame game, int raceCount) {
        OutputView.printResultHeader();
        for (int round = 0; round < raceCount; round++) {
            game.playRound();
            OutputView.printRoundResult(game.getCars());
        }
    }
}
