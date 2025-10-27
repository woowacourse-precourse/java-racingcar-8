package racingcar;

import java.util.List;
import racingcar.consoleIO.ConsoleInputUtils;
import racingcar.enums.Hint;

public class Application {
    public static void main(String[] args) {
        String racerNamesInput = ConsoleInputUtils.readInputWithHint(Hint.GET_CAR_NAME);
        String totalTryCountInput = ConsoleInputUtils.readInputWithHint(Hint.GET_TOTAL_MOVE_COUNT);

        List<String> racerNames = InputParser.parseListByDelimiter(racerNamesInput, ",");
        int totalTryCount = InputParser.parseInt(totalTryCountInput);

        CarRacingController carRacingController = CarRacingController.of(totalTryCount, racerNames, new RandomMoveStrategy());
        carRacingController.startRace();
    }
}
