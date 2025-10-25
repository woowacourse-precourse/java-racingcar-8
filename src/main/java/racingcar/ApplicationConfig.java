package racingcar;

import racingcar.adaptor.RaceSystemInputReader;
import racingcar.adaptor.RaceSystemOutputPrinter;
import racingcar.adaptor.RandomDriverSupplier;
import racingcar.hexagon.application.CarFactory;
import racingcar.hexagon.application.DriverSupplier;
import racingcar.hexagon.application.RacingCarFactory;
import racingcar.hexagon.application.RacingGameService;
import racingcar.hexagon.inbound.RacingGame;
import racingcar.hexagon.outbound.RaceBroadcaster;
import racingcar.hexagon.outbound.RaceInitializationReader;

public class ApplicationConfig {
    private final RacingGame racingGame;

    public ApplicationConfig() {
        RaceInitializationReader initReader = new RaceSystemInputReader();
        RaceBroadcaster raceBroadcaster = new RaceSystemOutputPrinter();
        DriverSupplier driverSupplier = new RandomDriverSupplier();
        CarFactory factory = new RacingCarFactory(driverSupplier);

        racingGame = new RacingGameService(initReader, raceBroadcaster, factory);
    }

    public RacingGame racingGame() {
        return racingGame;
    }
}
