package racingcar.controller;


import racingcar.model.UserRequest;
import racingcar.view.InputView;

public class RacingController {
    // 사용자로부터 입력 요청
    public UserRequest getInputByUser() {
        String carNames = InputView.carNames();
        String totalTurn = InputView.totalTurn();

        return new UserRequest(carNames, totalTurn);
    }

    // Racing 시작

    // 우승자 출력
}
