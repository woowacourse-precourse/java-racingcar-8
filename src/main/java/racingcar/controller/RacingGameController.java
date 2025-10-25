package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.MoveRule;
import racingcar.domain.Race;
import racingcar.domain.RoundSnapshot;
import racingcar.domain.WinnerResolver;
import racingcar.domain.generator.NumberGenerator;
import racingcar.io.InputView;
import racingcar.io.OutputView;
import racingcar.io.ResultFormatter;
import racingcar.support.ValidationUtils;

import java.util.ArrayList;
import java.util.List;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final NumberGenerator numberGenerator;
    private final MoveRule moveRule;
    private final WinnerResolver winnerResolver;

    // 테스트 검증용으로 남겨두는 상태 (유효 입력 값)
    private List<String> validatedCarNames;
    private int validatedAttemptCount;

    public RacingGameController(
            InputView inputView,
            OutputView outputView,
            NumberGenerator numberGenerator,
            MoveRule moveRule,
            WinnerResolver winnerResolver
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.numberGenerator = numberGenerator;
        this.moveRule = moveRule;
        this.winnerResolver = winnerResolver;
    }

    public void run() {
        // 1. 입력 받고 검증한다.
        //    유효하지 않으면 ValidationUtils가 IllegalArgumentException을 던진다.
        //    컨트롤러는 예외를 잡지 않고 그대로 던져서 출력 없이 종료한다.
        readAndValidateUserInput();

        // 2. 도메인 조립 및 레이스 실행
        Cars cars = createCars(validatedCarNames);
        Race race = new Race(cars, validatedAttemptCount, numberGenerator, moveRule);
        race.play();

        // 3. 출력
        outputView.printExecutionHeader();
        printAllRounds(race.getRoundSnapshots());

        List<String> winners = winnerResolver.resolveWinners(cars);
        String winnersLine = ResultFormatter.formatWinners(winners);
        outputView.printWinners(winnersLine);
    }

    private void readAndValidateUserInput() {
        String rawNames = inputView.readCarNames();
        String rawAttemptCount = inputView.readAttemptCount();

        List<String> carNames = ValidationUtils.parseAndValidateNames(rawNames);
        int attemptCount = ValidationUtils.parseAndValidateAttemptCount(rawAttemptCount);

        this.validatedCarNames = carNames;
        this.validatedAttemptCount = attemptCount;
    }


    private Cars createCars(List<String> names) {
        List<Car> carsList = new ArrayList<>();
        for (String name : names) {
            carsList.add(new Car(name));
        }
        return new Cars(carsList);
    }

    private void printAllRounds(List<RoundSnapshot> roundSnapshots) {
        for (RoundSnapshot roundSnapshot : roundSnapshots) {
            List<String> formattedLines =
                    ResultFormatter.formatRoundSnapshots(roundSnapshot.getCars());
            outputView.printRoundResult(formattedLines);
        }
    }

    // ===== 테스트에서 확인할 수 있도록 노출 =====
    public List<String> getValidatedCarNames() {
        return validatedCarNames;
    }

    public int getValidatedAttemptCount() {
        return validatedAttemptCount;
    }
}
