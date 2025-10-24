package racingcar.controller;

import racingcar.domain.Cars;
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

    /**
     * 사용자로부터 자동차 이름들을 입력받아 Cars 객체를 생성합니다.
     */
    private Cars setupCars() {
        // 1. InputView.readCarNames() 호출
        // 2. 입력값으로 Cars 객체 생성 (생성자에서 유효성 검사)
        // 3. 유효성 검사 실패 시(IllegalArgumentException)는 Application.java에서 처리됨
        return null; // 임시 반환
    }

    /**
     * 사용자로부터 시도할 횟수를 입력받습니다.
     */
    private int getTryCount() {
        // 1. InputView.readTryCount() 호출
        // 2. InputView.validateTryCount()로 유효성 검사
        // 3. 유효성 검사 실패 시(IllegalArgumentException)는 Application.java에서 처리됨
        // 4. 숫자로 변환하여 반환
        return 0; // 임시 반환
    }

    /**
     * 주어진 횟수만큼 경주 라운드를 진행합니다.
     */
    private void playRounds(int tryCount, Cars cars) {
        // TODO: for문 사용 (depth 1)
        // 1. cars.moveAll() 호출 (depth 2)
        // 2. OutputView.printRoundResult(cars.getCars()) 호출 (depth 2)
    }

    /**
     * 최종 우승자를 찾아 출력합니다.
     */
    private void showWinners(Cars cars) {
        // TODO:
        // 1. cars.findWinners() 호출
        // 2. OutputView.printWinners() 호출
    }
}
