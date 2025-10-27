package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputView {
    public List<Car> readCars() {
        System.out.print("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = readLine();

        validateCarNames(input);

        String[] names = input.split(",");
        return Arrays.stream(names).map(name -> new Car(name.trim())).toList();
    }
    public int readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
            String input = readLine();
            validateTryCount(input);
        return Integer.parseInt(input);
    }

    public void validateCarNames(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        String[] names = input.split(",");
        Set<String> uniqueNames = new HashSet<>();

        for (String name : names) {
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
            if (!uniqueNames.add(name)) {
                throw new IllegalArgumentException("자동차 이름아 중복되었습니다. ");
            }
        }
    }

    public void validateTryCount(String input) {
        try {
            int tryCount = Integer.parseInt(input);
            if (tryCount < 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 1이상의 정수이어야 합니다");
        }
    }
}
