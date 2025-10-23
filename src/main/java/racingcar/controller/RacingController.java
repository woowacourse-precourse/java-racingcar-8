package racingcar.controller;


import java.util.List;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.model.Validator;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    private RacingService racingService;

    // 사용자로부터 입력 요청
    public RacingRequest getInputByUser() {
        String carNames = InputView.carNames();
        String totalTurn = InputView.totalTurn();

        return new RacingRequest(totalTurn, carNames);
    }

    // 검증
    public void validateUserRequest(RacingRequest request) {
        Validator.validateCarNames(request);
        Validator.validateTotalTurn(request);
    }

    // Racing 시작
    public void processRacing(RacingRequest request) {
        OutputView.resultHeader();

        this.racingService = new RacingService(request);
        racingService.playRacingGame();
    }

    // Racing 결과
    public RacingResponse getRacingResult() {
        List<String> winnerList = racingService.getWinnerNames();
        return new RacingResponse(winnerList);
    }

    // 우승자 출력
    public void printResult(RacingResponse response) {
        OutputView.winner(response);
    }
}
