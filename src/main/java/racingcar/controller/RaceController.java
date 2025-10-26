package racingcar.controller;

import static racingcar.util.Converter.*;
import static racingcar.util.Parser.*;
import static racingcar.util.CarValidator.*;
import static racingcar.util.RoundValidator.*;
import static racingcar.view.InputView.*;
import static racingcar.view.OutputView.*;

import java.util.List;
import racingcar.service.RaceService;

public class RaceController {

    public static final String ENTER_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String ENTER_ROUND = "시도할 횟수는 몇 회인가요?";
    public static final String WINNER_ANNOUNCEMENT = "최종 우승자 : ";
    public static final String EXECUTION_RESULT_ANNOUNCEMENT = "실행 결과";

    private RaceService raceService;

    public void run() {
        List<String> carNames = getCarNames();
        int round = getRound();
        raceService = new RaceService(carNames);
        executeRace(round);
        String winnersNames = raceService.findWinners();
        print(WINNER_ANNOUNCEMENT + winnersNames);
    }

    private void executeRace(int round) {
        printEmptyLine();
        print(EXECUTION_RESULT_ANNOUNCEMENT);
        for (int i = 0; i < round; i++) {
            raceService.executeRound();
            print(raceService.getResult());
            printEmptyLine();
        }
    }

    private List<String> getCarNames() {
        print(ENTER_CAR_NAMES);
        String carNamesInput = getInput();
        List<String> parsedCarNames = parse(carNamesInput);
        validateNumber(parsedCarNames);
        return parsedCarNames;
    }

    private int getRound() {
        print(ENTER_ROUND);
        String roundInput = getInput();
        int round = convertToInt(roundInput);
        validate(round);
        return round;
    }
}
