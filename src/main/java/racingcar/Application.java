package racingcar;

import racingcar.domain.service.RaceService;

public class Application {
    public static void main(String[] args) {
        new RaceService().startRace();
    }
}
