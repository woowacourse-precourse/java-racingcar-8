package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.config.AppConfig;
import racingcar.controller.CarController;
import racingcar.repository.CarRepository;
import racingcar.service.CarService;
import racingcar.util.Validator;
import racingcar.view.PrintProxy;
import racingcar.view.PrintTarget;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Application {

    public static void main(String[] args) {
        AppConfig.getAppConfig().getCarController().run();
    }
}
