package racingcar.hexagon.outbound;

import racingcar.hexagon.domain.Race;

public interface RaceBroadcaster {
    void announceStart();

    void relayScore(Race race);

    void announceResult(Race race);
}