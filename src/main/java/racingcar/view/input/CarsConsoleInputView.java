package racingcar.view.input;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import racingcar.view.exception.EmptyCarNameInputException;
import racingcar.view.exception.InvalidCarInputFormatException;

import java.util.ArrayList;
import java.util.List;

public class CarsConsoleInputView implements CarsInputView {

    private static final String INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)\n";

    @Override
    public List<Car> generateInputList() {
        System.out.print(INPUT_MESSAGE);
        String names = Console.readLine();
        validateEmptyName(names);
        validateInputNameCount(names);
        return parseCars(names);
    }

    private List<Car> parseCars(String names) {
        String[] nameArray = names.split(",");
        List<Car> cars = new ArrayList<>();
        for (String name : nameArray) {
            cars.add(new Car(name.trim()));
        }
        return cars;
    }

    private void validateEmptyName(String names) {
        String[] result = names.split(",");
        for (String name : result) {
            if (name.isBlank()) {
                throw new EmptyCarNameInputException();
            }
        }
    }

    private void validateInputNameCount(String names) {
        String[] result = names.split(",");
        long commaCount = names.chars().filter(c -> c == ',').count();
        if (result.length != commaCount + 1) {
            throw new InvalidCarInputFormatException();
        }
    }
}