package racingcar.controller;


import java.util.List;
import racingcar.model.Racing;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.model.Validator;
import racingcar.service.RacingService;
import racingcar.view.OutputView;

public class RacingController {
    private RacingService racingService;

    // 생성자
    private RacingController(RacingService racingService) {
        this.racingService = racingService;
    }

    // 정적 팩토리
    public static RacingController requestOf(RacingRequest request) {
        Validator.validateRacingRequest(request);

        OutputView.resultHeader();

        RacingService racingService = RacingService.requestOf(request);
        return new RacingController(racingService);
    }

    // Racing 시작
    public RacingResponse processRacing() {
        racingService.playRacingGame();

        List<Racing> racingContainer = racingService.getRacingContainer();
        List<String> winnerList = racingService.getWinnerNames();
        return new RacingResponse(racingContainer, winnerList);
    }
}
