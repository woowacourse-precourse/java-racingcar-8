package racingcar.controller;


import racingcar.model.RacingRequest;
import racingcar.model.Validator;
import racingcar.service.RacingService;
import racingcar.view.InputView;

public class RacingController {
    private RacingService racingService;

    // 사용자로부터 입력 요청
    public RacingRequest getInputByUser() {
        String carNames = InputView.carNames();
        String totalTurn = InputView.totalTurn();

        return new RacingRequest(carNames, totalTurn);
    }

    // 검증
    public void validateUserRequest(RacingRequest request) {
        Validator.validateCarNames(request);
        Validator.validateTotalTurn(request);
    }

    // Racing 시작

    // 우승자 출력
}
