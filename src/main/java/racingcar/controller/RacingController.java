package racingcar.controller;


import java.util.List;
import racingcar.domain.NameList;
import racingcar.domain.Racing;
import racingcar.controller.dto.RacingRequest;
import racingcar.controller.dto.RacingResponse;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.view.RacingView;

public class RacingController {
    private final RacingService racingService;
    private final RacingView racingView;

    public RacingController(RacingService racingService, RacingView racingView) {
        this.racingService = racingService;
        this.racingView = racingView;
    }

    public static RacingController viewOf(RacingView racingView) {
        InputView inputView = racingView.getInput();
        RacingRequest request = inputView.getRacingRequest();

        RacingService racingService = RacingService.requestOf(request);
        return new RacingController(racingService, racingView);
    }

    public void run() {
        racingService.processRacing();

        List<Racing> racingContainer = racingService.getRacingContainer();
        NameList winnerNames = racingService.getWinnerNames();

        RacingResponse response = new RacingResponse(racingContainer, winnerNames);

        OutputView outputView = racingView.getOutput();
        outputView.result(response);
    }
}
