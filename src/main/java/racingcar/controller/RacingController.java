package racingcar.controller;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.domain.TryCount;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        // 자동차 이름
        Cars cars = racingCars();
        // 시도할 횟수
        TryCount tryCount = getTryCount();

        System.out.println("\n실행 결과");

        // 시도 횟수만큼 경주 진행 및 결과 출력하기
        for (int i = 0; i < tryCount.getCount(); i++) {
            cars.raceRound();
            outputView.outputRacingResult(cars.getCars());
        }

        // 최종 우승자 출력
        List<String> winners = cars.findWinners();
        outputView.outputWinners(winners);
    }

    /**
     * 유효한 자동차 이름들을 입력받아 Cars 객체를 생성하기
     */
    private Cars racingCars() {
        String carNamesInput = inputView.inputCarNames();
        return new Cars(carNamesInput);
    }

    /**
     * 유효한 시도 횟수를 입력하기
     */
    private TryCount getTryCount() {
        String tryCountInput = inputView.inputTryCount();
        return new TryCount(tryCountInput);
    }
}
