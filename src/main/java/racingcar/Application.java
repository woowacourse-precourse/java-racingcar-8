package racingcar;

import racingcar.service.RacingcarService;

public class Application {
    public static void main(String[] args) {
        RacingcarService racingcarService = new RacingcarService();
        racingcarService.startRace();
    }
}
