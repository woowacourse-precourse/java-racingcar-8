package racingcar.controller;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.dto.CarDto;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {

    public void run() {
        // 1. 자동차 이름 입력 및 Cars 객체 생성
        Cars cars = setupCars();

        // 2. 시도할 횟수 입력
        int tryCount = getTryCount();

        // 3. 실행 결과 출력 헤더
        OutputView.printResultMessageHeader();

        // 4. 시도 횟수만큼 경주 진행
        playRounds(tryCount, cars);

        // 5. 최종 우승자 발표
        showWinners(cars);
    }

    // 사용자로부터 자동차 이름들을 입력받아 Cars 객체를 생성합니다.
    private Cars setupCars() {
        String carNamesInput = InputView.readCarNames();
        return new Cars(carNamesInput);
    }

    // 사용자로부터 시도할 횟수를 입력받습니다.
    private int getTryCount() {
        String tryCountInput = InputView.readTryCount();
        InputView.validateTryCount(tryCountInput);
        return Integer.parseInt(tryCountInput);
    }

    // 주어진 횟수만큼 경주 라운드를 진행합니다.
    private void playRounds(int tryCount, Cars cars) {
        for (int i = 0; i < tryCount; i++) {
            playSingleRound(cars);
        }
    }

    private void playSingleRound(Cars cars) {
        cars.moveAll();
        List<CarDto> carSnapshots = cars.getCarSnapshots();
        OutputView.printRoundResult(carSnapshots);
    }

    // 최종 우승자를 찾아 출력합니다.
    private void showWinners(Cars cars) {
        List<String> winnerNames = cars.findWinners();
        OutputView.printWinners(winnerNames);
    }
}
