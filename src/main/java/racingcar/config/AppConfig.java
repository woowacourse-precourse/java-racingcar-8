package racingcar.config;

import racingcar.application.InputParsingService;
import racingcar.application.RaceService;
import racingcar.application.provided.InputParser;
import racingcar.application.required.RaceProgressPort;
import racingcar.application.provided.RaceStarter;
import racingcar.domain.Car;
import racingcar.domain.DefaultEngine;
import racingcar.domain.Engine;

public class AppConfig {
    public static InputParser inputParser(){
        return new InputParsingService();
    }

    public static Engine engine(){
        return new DefaultEngine();
    }

    public static Car car(String name){
        return new Car(name, engine());
    }

    public static RaceStarter raceStarter(RaceProgressPort port){
        return new RaceService(port);
    }
}
