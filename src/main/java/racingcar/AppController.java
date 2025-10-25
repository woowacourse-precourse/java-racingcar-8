package racingcar;

import java.util.List;
import racingcar.domain.Car;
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

        // 입력값이 구분자로만 이루어질 경우 -> 리스트가 empty 예외 처리
        InputValidator.notEmpty(carNames, ExceptionMessage.INVALID_CHARACTER.getMessage());

        CarValidator.carNameFormat(carNames);

        Car car = new Car(carNames);
    }

}
