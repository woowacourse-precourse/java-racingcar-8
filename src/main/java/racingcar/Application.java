package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        ResultFormatter resultFormatter = new ResultFormatter();
        Validator validator = new Validator();
        RacingCar racingCar = new RacingCar(inputView,validator,resultFormatter);

        racingCar.execute();
    }
}
