package racingcar.controller;


import java.util.List;
import racingcar.model.Racing;
import racingcar.model.RacingRequest;
import racingcar.model.RacingResponse;
import racingcar.service.RacingService;

public class RacingController {
    private final RacingService racingService;

    public RacingController(RacingService racingService) {
        this.racingService = racingService;
    }

    public static RacingController requestOf(RacingRequest request) {
        RacingService racingService = RacingService.requestOf(request);
        return new RacingController(racingService);
    }

    public RacingResponse run() {
        racingService.processRacing();

        List<Racing> racingContainer = racingService.getRacingContainer();
        List<String> winnerNames = racingService.getWinnerNames();

        return new RacingResponse(racingContainer, winnerNames);
    }
}
