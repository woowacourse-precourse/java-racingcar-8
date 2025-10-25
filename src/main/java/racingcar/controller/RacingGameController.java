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
        // 1. 입력 받기
        String rawNames = inputView.readCarNames();
        String rawAttemptCount = inputView.readAttemptCount();

        // 2. 입력 검증 및 파싱
        List<String> carNames = ValidationUtils.parseAndValidateNames(rawNames);
        int attemptCount = ValidationUtils.parseAndValidateAttemptCount(rawAttemptCount);

        // 테스트에서도 확인할 수 있게 저장
        this.validatedCarNames = carNames;
        this.validatedAttemptCount = attemptCount;

        // 3. 도메인 객체 조립
        Cars cars = createCars(carNames);

        Race race = new Race(
                cars,
                attemptCount,
                numberGenerator,
                moveRule
        );

        // 4. 레이스 실행
        race.play();

        // 5. 출력 시작
        outputView.printExecutionHeader();

        // 6. 라운드별 결과 출력
        printAllRounds(race.getRoundSnapshots());

        // 7. 우승자 결정
        List<String> winners = winnerResolver.resolveWinners(cars);

        // 8. 최종 우승자 문자열 포맷
        String winnersLine = ResultFormatter.formatWinners(winners);

        // 9. 최종 우승자 출력
        outputView.printWinners(winnersLine);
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
