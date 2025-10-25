package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    public List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        List<String> names = Arrays.stream(input.split(",")).map(String::trim).collect(Collectors.toList());

        if (names.isEmpty() || names.stream().anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }

        long uniqueCount = names.stream().distinct().count();
        if (uniqueCount != names.size()) {
            throw new IllegalArgumentException("자동차 이름이 중복됩니다.");
        }

        boolean hasTooLongName = names.stream().anyMatch(name -> name.length() > 5);
        if (hasTooLongName) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }

        return names;
    }

    public int inputTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();

        int tryCount;
        try {
            tryCount = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return tryCount;
    }


}
