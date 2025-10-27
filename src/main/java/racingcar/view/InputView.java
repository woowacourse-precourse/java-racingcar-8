package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InputView {

    public static List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine().trim();

        if (input.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        List<String> names = Stream.of(input.split(","))
                .map(String::trim) // 공백 제거
                .collect(Collectors.toList());

        // 유효성 검사
        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다.");
            }
        }

        return names;
    }

    public static int inputTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine().trim();

        try {
            int count = Integer.parseInt(input);
            if (count <= 0) throw new IllegalArgumentException("시도 횟수는 양수여야 합니다.");
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
