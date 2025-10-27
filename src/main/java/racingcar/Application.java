package racingcar;

import racingcar.io.RacingCarReader;
import racingcar.io.RacingCarWriter;
import racingcar.validator.RacingCarInputValidator;

/**
 * main 로직 실행 클래스
 */
public class Application {
    public static void main(String[] args) {
        RacingCarInputValidator racingCarInputValidator = new RacingCarInputValidator();
        RacingCarReader reader = new RacingCarReader(racingCarInputValidator);
        RacingCarWriter writer = new RacingCarWriter();
        RacingGame game = new RacingGame(reader, writer);

        game.racingGameRun();
    }
}
