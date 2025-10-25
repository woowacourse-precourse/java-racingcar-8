package racingcar.hexagon.outbound;

import racingcar.hexagon.domain.Race;

public interface RaceBroadcaster {
    void broadcast(Race race);
}
