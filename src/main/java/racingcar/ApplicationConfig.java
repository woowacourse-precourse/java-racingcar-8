package racingcar;

import racingcar.adaptor.ApplicationInputReader;
import racingcar.adaptor.ApplicationOutputWriter;
import racingcar.adaptor.RandomDriverSupplier;
import racingcar.hexagon.application.CarFactory;
import racingcar.hexagon.application.DriverSupplier;
import racingcar.hexagon.application.RacingCarFactory;
import racingcar.hexagon.application.RacingGameService;
import racingcar.hexagon.inbound.RacingGame;
import racingcar.hexagon.outbound.RaceBroadcaster;
import racingcar.hexagon.outbound.RaceInitializationProvider;

public class ApplicationConfig {
    private final RacingGame racingGame;

    public ApplicationConfig() {
        RaceInitializationProvider initReader = new ApplicationInputReader();
        RaceBroadcaster raceBroadcaster = new ApplicationOutputWriter();
        DriverSupplier driverSupplier = new RandomDriverSupplier();
        CarFactory factory = new RacingCarFactory(driverSupplier);

        racingGame = new RacingGameService(initReader, raceBroadcaster, factory);
    }

    public RacingGame racingGame() {
        return racingGame;
    }
}
