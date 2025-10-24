package racingcar.controller;


import java.util.List;
import racingcar.model.Racing;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.model.Validator;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    private RacingService racingService;
    private InputView inputView;
    private OutputView outputView;

    // 생성자
    private RacingController(RacingService racingService) {
        this.racingService = racingService;
    }

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;

        RacingRequest request = inputView.getRacingRequest();
        this.racingService = RacingService.requestOf(request);
    }

    // 정적 팩토리
    public static RacingController requestOf(RacingRequest request) {
        Validator.validateRacingRequest(request);

        RacingService racingService = RacingService.requestOf(request);
        return new RacingController(racingService);
    }

    // Racing 시작
    public void processRacing() {
        racingService.playRacingGame();

        List<Racing> racingContainer = racingService.getRacingContainer();
        List<String> winnerNames = racingService.getWinnerNames();
        RacingResponse response =  new RacingResponse(racingContainer, winnerNames);

        outputView.result(response);
    }
}
