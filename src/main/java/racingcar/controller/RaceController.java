package racingcar.controller;

import racingcar.service.RaceService;


public class RaceController {
    private final RaceService raceService = new RaceService();

    public void race(String cars, String rab) {
        raceService.init(cars, rab);
    }
}
