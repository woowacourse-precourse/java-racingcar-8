package racingcar.config;

import racingcar.application.InputParsingService;
import racingcar.application.provided.InputParser;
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
}
