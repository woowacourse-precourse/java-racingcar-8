package racingcar;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        // 입력
        String carNamesInput = InputView.readCarNames();
        String tryCountInput = InputView.readTryCount();

        // 게임 객체 생성
        RacingGame game = new RacingGame(carNamesInput, tryCountInput);

        // 게임 실행
        game.run();

        // 결과 출력
        List<String> winnerNames = game.getWinnerNames();
        OutputView.printWinners(winnerNames);
    }
}
