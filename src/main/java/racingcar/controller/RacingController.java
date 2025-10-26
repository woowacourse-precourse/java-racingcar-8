package racingcar.controller;

import racingcar.model.Cars;
import racingcar.model.NumberGenerator;
import racingcar.model.RandomNumber;
import racingcar.model.TryCount;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

/**
 * 전체 애플리케이션의 흐름을 제어하는 클래스입니다.
 */
public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    /**
     * View 역할을 하는 클래스를 생성합니다.
     */
    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    /**
     * View와 Model 단위 클래스간 정보 교환을 진행합니다.
     * 입력, 차수 진행, 최종결과 출력순으로 진행됩니다.
     *
     * @throws IllegalArgumentException 자동차의 이름 오류, 시행 횟수 오류 등에 의해 발생합니다.
     */
    public void run() {
        List<String> carNames = List.of(inputView.readCarNames().split(","));
        String countInput = inputView.readAttempts();

        Cars cars = new Cars(carNames);
        TryCount trycount = new TryCount(countInput);

        int tryCount = trycount.getCount();

        NumberGenerator randomGenerator = new RandomNumber();

        outputView.printExecutionHeader();

        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(randomGenerator);
            outputView.printExecutionResults(cars.getStatements());
        }

        outputView.printWinnerHeader();
        outputView.printWinner(cars.winner());
    }
}
