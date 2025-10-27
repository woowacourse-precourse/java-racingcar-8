package racingcar.hexagon.application;

import racingcar.hexagon.domain.Cars;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.domain.Turn;
import racingcar.hexagon.inbound.RacingGame;
import racingcar.hexagon.outbound.RaceBroadcaster;
import racingcar.hexagon.outbound.RaceInitializationProvider;

public class RacingGameService implements RacingGame {
    private final RaceInitializationProvider initProvider;
    private final RaceBroadcaster broadcaster;
    private final CarFactory factory;

    public RacingGameService(RaceInitializationProvider initProvider,
                             RaceBroadcaster broadcaster,
                             CarFactory factory) {
        this.initProvider = initProvider;
        this.broadcaster = broadcaster;
        this.factory = factory;
    }

    @Override
    public void start() {
        Race race = prepare();

        broadcaster.announceStart();

        while (race.isAdvanceable()) {
            race = race.advance();
            broadcaster.relayScore(race);
        }

        broadcaster.announceResult(race);
    }

    private Race prepare() {
        RaceInitialization init = initProvider.get();

        Turn turn = init.turn();
        Cars cars = factory.product(init.names());

        return Race.newOf(turn, cars);
    }

}
