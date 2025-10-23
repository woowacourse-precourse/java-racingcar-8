package racingcar;

import camp.nextstep.edu.missionutils.Console;
import validator.InputValidator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String userInput = Console.readLine();
        InputValidator.validateUserInput(userInput);
    }
}
