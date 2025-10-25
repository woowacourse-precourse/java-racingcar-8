package racingcar.controller;


import java.util.List;
import racingcar.model.Racing;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.view.RacingView;

public class RacingController {
    private final RacingService racingService;
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(RacingService racingService, InputView inputView, OutputView outputView) {
        this.racingService = racingService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public static RacingController viewOf(RacingView view) {
        InputView inputView = view.getInput();
        OutputView outputView = view.getOutput();

        RacingRequest request = inputView.getRacingRequest();
        RacingService racingService = RacingService.requestOf(request);

        return new RacingController(racingService, inputView, outputView);
    }

    public void run() {
        racingService.processRacing();

        List<Racing> racingContainer = racingService.getRacingContainer();
        List<String> winnerNames = racingService.getWinnerNames();

        RacingResponse response =  new RacingResponse(racingContainer, winnerNames);
        outputView.result(response);
    }
}
