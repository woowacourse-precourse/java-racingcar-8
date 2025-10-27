package racingcar;

import racingcar.adaptor.ApplicationInputProvider;
import racingcar.adaptor.ApplicationOutputWriter;
import racingcar.adaptor.InputLineConverter;
import racingcar.adaptor.InputLineReader;
import racingcar.adaptor.NamesConverter;
import racingcar.adaptor.RandomDriverSupplier;
import racingcar.adaptor.ScoreFormatter;
import racingcar.adaptor.TurnConverter;
import racingcar.adaptor.WinnerFormatter;
import racingcar.hexagon.application.CarFactory;
import racingcar.hexagon.application.DriverSupplier;
import racingcar.hexagon.application.RacingCarFactory;
import racingcar.hexagon.application.RacingGameService;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Turn;
import racingcar.hexagon.inbound.RacingGame;
import racingcar.hexagon.outbound.RaceBroadcaster;
import racingcar.hexagon.outbound.RaceInitializationProvider;

public class ApplicationConfig {
    private final RacingGame racingGame;

    public ApplicationConfig() {
        RaceInitializationProvider initializationProvider = createRaceInitializationProvider();
        RaceBroadcaster raceBroadcaster = createRaceBroadCater();
        CarFactory carFactory = createCarFactory();

        racingGame = new RacingGameService(initializationProvider, raceBroadcaster, carFactory);
    }

    public RacingGame racingGame() {
        return racingGame;
    }

    private RaceInitializationProvider createRaceInitializationProvider() {
        InputLineReader inputLineReader = new InputLineReader();
        InputLineConverter<Names> namesConverter = new NamesConverter();
        InputLineConverter<Turn> turnConverter = new TurnConverter();

        return new ApplicationInputProvider(inputLineReader, namesConverter, turnConverter);
    }

    private RaceBroadcaster createRaceBroadCater() {
        ScoreFormatter scoreFormatter = new ScoreFormatter();
        WinnerFormatter winnerFormatter = new WinnerFormatter();

        return new ApplicationOutputWriter(scoreFormatter, winnerFormatter);
    }

    private CarFactory createCarFactory() {
        DriverSupplier driverSupplier = new RandomDriverSupplier();

        return new RacingCarFactory(driverSupplier);
    }
}
