package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import racingcar.domain.CarName;
import racingcar.domain.Cars;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private static final String CAR_NAMES_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ROUNDS_PROMPT = "시도할 횟수는 몇 회인가요?";
    private static final String INVALID_ROUNDS_ERROR = "시도 횟수는 숫자여야 합니다.";
    private static final String INVALID_ROUNDS_RANGE_ERROR = "시도 횟수는 1 이상이어야 합니다.";
    
    public Cars readCarNames() {
        System.out.println(CAR_NAMES_PROMPT);
        String input = Console.readLine();
        return parseCarNames(input);
    }
    
    private Cars parseCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }
        
        List<String> nameStrings = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        
        List<Car> cars = nameStrings.stream()
                .map(name -> new Car(new CarName(name)))
                .collect(Collectors.toList());
        
        return new Cars(cars);
    }
    
    public int readRounds() {
        System.out.println(ROUNDS_PROMPT);
        String input = Console.readLine();
        return parseRounds(input);
    }
    
    private int parseRounds(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }
        
        try {
            int rounds = Integer.parseInt(input.trim());
            if (rounds <= 0) {
                throw new IllegalArgumentException(INVALID_ROUNDS_RANGE_ERROR);
            }
            return rounds;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_ROUNDS_ERROR);
        }
    }
}
