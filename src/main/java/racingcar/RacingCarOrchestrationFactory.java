package racingcar;

import racingcar.client.RacingCarView;
import racingcar.client.converter.Converter;
import racingcar.client.converter.StringToRacingCarsConverter;
import racingcar.dto.RacingCars;
import racingcar.io.IOConsoleHandler;
import racingcar.io.IOHandler;
import racingcar.service.MoveStrategy;
import racingcar.service.RacingService;
import racingcar.service.RandomMoveStrategy;

public final class RacingCarOrchestrationFactory {

    private RacingCarOrchestrationFactory() {}

    public static RacingCarOrchestration createConsoleAndRandomRacingCarOrchestration() {
        IOHandler ioHandler = new IOConsoleHandler();
        Converter<RacingCars, String> converter = new StringToRacingCarsConverter();
        RacingCarView racingCarView = new RacingCarView(ioHandler, converter);

        MoveStrategy moveStrategy = new RandomMoveStrategy();
        RacingService racingService = new RacingService(moveStrategy);

        return new RacingCarOrchestration(racingCarView, racingService);
    }

}
