package racingcar;

import java.util.List;
import racingcar.domain.Cars;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.message.ExceptionMessage;
import racingcar.message.OutputMessage;
import racingcar.parse.Parse;
import racingcar.validation.CarValidator;
import racingcar.validation.InputValidator;

public class AppController {

    public void run() {
        Output.print(OutputMessage.INPUT_GUIDE_CAR_NAME.getMessage());
        String carNamesInput = Input.readLine();

        InputValidator.notEmpty(carNamesInput, ExceptionMessage.EMPTY_INPUT.getMessage());

        List<String> carNames = Parse.splitByDelimiter(carNamesInput);

        // 자동차가 갯수, 이름 형식 검증
        CarValidator.validate(carNames);

        Cars cars = new Cars(carNames);

        Output.print(OutputMessage.INPUT_GUIDE_TRY_COUNT.getMessage());
        int tryCount = Parse.parseInt(Input.readLine());

        Output.print("\n" + OutputMessage.OUTPUT_RESULT_TITLE.getMessage());
        cars.race(tryCount);

        Output.printFinalWinners(cars.getWinners());
    }

}
