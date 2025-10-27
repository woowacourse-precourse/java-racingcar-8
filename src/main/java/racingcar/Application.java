package racingcar;

import racingcar.app.RacingApplication;
import racingcar.app.RacingGameConfig;

public class Application {

    public static void main(String[] args) {
        RacingGameConfig racingGameConfig = new RacingGameConfig();
        RacingApplication racingApplication = racingGameConfig.racingApplication();

        racingApplication.run();
    }

}
