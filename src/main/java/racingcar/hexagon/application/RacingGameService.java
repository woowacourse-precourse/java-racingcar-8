package racingcar.hexagon.application;

import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.domain.Turn;
import racingcar.hexagon.inbound.RacingGame;
import racingcar.hexagon.outbound.RaceBroadcaster;
import racingcar.hexagon.outbound.RaceInitializationProvider;

public class RacingGameService implements RacingGame {
    private final RaceInitializationProvider initReader;
    private final RaceBroadcaster broadcaster;
    private final CarFactory factory;

    public RacingGameService(RaceInitializationProvider initReader,
                             RaceBroadcaster broadcaster,
                             CarFactory factory) {
        this.initReader = initReader;
        this.broadcaster = broadcaster;
        this.factory = factory;
    }

    @Override
    public void start() {
        final Race race = prepare();

        broadcaster.announceStart();

        while (race.isAdvanceable()) {
            advance(race);
        }

        broadcaster.announceResult(race.copy());
    }

    private Race prepare() {
        RaceInitialization init = initReader.getInit();
        Names names = init.names();
        Turn turn = init.turn();

        Cars cars = createBy(names);

        return Race.newOf(turn, cars);
    }

    private Cars createBy(Names names) {
        Cars cars = new Cars();

        for (Name name : names) {
            Car car = factory.product(name);
            cars.add(car);
        }

        return cars;
    }

    private void advance(Race race) {
        race.advance();
        broadcaster.relayScore(race.copy());
    }
}
