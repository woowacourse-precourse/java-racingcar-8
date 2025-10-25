package racingcar.hexagon.application;

import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.domain.Rounds;
import racingcar.hexagon.inbound.RacingGame;
import racingcar.hexagon.outbound.RaceBroadcaster;
import racingcar.hexagon.outbound.RaceInitializationReader;

public class RacingGameService implements RacingGame {
    private final RaceInitializationReader initReader;
    private final RaceBroadcaster broadcaster;
    private final CarFactory factory;

    public RacingGameService(RaceInitializationReader initReader,
                             RaceBroadcaster broadcaster,
                             CarFactory factory) {
        this.initReader = initReader;
        this.broadcaster = broadcaster;
        this.factory = factory;
    }

    @Override
    public void start() {
        RaceInitialization init = initReader.getInit();
        Race race = prepare(init);

        broadcaster.publishStart(race);
        Race finished = play(race, broadcaster);
        broadcaster.announceWinner(finished);
    }

    private Race prepare(RaceInitialization init) {
        Names names = init.names();
        Rounds rounds = init.rounds();

        Cars cars = assign(names);

        return Race.init(rounds, cars);
    }

    private Race play(Race race, RaceBroadcaster broadcaster) {
        while (race.isNotFinished()) {
            race.progressRound();
            Race copied = race.copy();
            broadcaster.relayScores(copied);
        }

        return race;
    }

    private Cars assign(Names names) {
        Cars cars = new Cars();

        for (Name name : names) {
            Car car = factory.product(name);
            cars.append(car);
        }

        return cars;
    }
}
