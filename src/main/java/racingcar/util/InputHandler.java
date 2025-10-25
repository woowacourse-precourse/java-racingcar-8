package racingcar.util;

import java.util.Arrays;
import java.util.List;
import camp.nextstep.edu.missionutils.Console;
import racingcar.validator.CarNameValidator;
import racingcar.validator.AttemptValidator;

public class InputHandler {
    public static List<String> getCarNames(){
		String input = Console.readLine();
		return parseCarNames(input);
	}

    public static List<String> parseCarNames(String input){
        String[] names = input.split(",");
		List<String> nameList = Arrays.asList(names);
		CarNameValidator.validate(nameList);
		return nameList;
    }

	public static int getAttempts(){
		String input = Console.readLine();
		return AttemptValidator.validateAndParse(input);
	}
	
}
