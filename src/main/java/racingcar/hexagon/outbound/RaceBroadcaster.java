package racingcar.hexagon.outbound;

import racingcar.hexagon.domain.Race;

public interface RaceBroadcaster {
    void publishStart(Race race);

    void relayScores(Race race);

    void announceWinner(Race race);
}