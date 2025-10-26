package racingcar;

import racingcar.client.RacingCarView;
import racingcar.dto.SetupInput;
import racingcar.service.RacingService;
import racingcar.service.dto.RaceResult;

public class RacingCarOrchestration {

    private final RacingCarView racingCarView;
    private final RacingService racingService;

    public RacingCarOrchestration(RacingCarView racingCarView, RacingService racingService) {
        this.racingCarView = racingCarView;
        this.racingService = racingService;
    }

    public void run()
    {
        SetupInput input = racingCarView.reqeustSetupInput();
        RaceResult raceResult = racingService.race(input.tryCount(), input.racingCars());
        racingCarView.renderRacingResult(raceResult);
    }
}
