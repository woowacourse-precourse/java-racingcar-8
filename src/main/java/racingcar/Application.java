package racingcar;

import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        InputView in = new InputView();
        OutputView out = new OutputView();

        String[] names = parseNames(in.readRawNames());
        validateNames(names);
        int attempts = parsePositiveInt(in.readAttempts());

        Cars cars = new Cars(Arrays.stream(names).collect(Collectors.toList()));
        out.printTitle();
        for (int i = 0; i < attempts; i++) {
            cars = cars.moveRound();
            out.printRound(cars);
        }

        List<String> winners = cars.winners();
        out.printWinners(winners);
    }

    private static String[] parseNames(String input) {
        if (input == null) return new String[0];
        return Arrays.stream(input.split(","))
            .map(String::trim)
            .toArray(String[]::new);
    }

    private static void validateNames(String[] names) {
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 최소 1개 이상이어야 합니다.");
        }
        for (String n : names) {
            if (n.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
            if (n.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + n);
            }
        }
    }

    private static int parsePositiveInt(String text) {
        try {
            int v = Integer.parseInt(text.trim());
            if (v < 1) throw new NumberFormatException();
            return v;
        } catch (Exception e) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 숫자여야 합니다.");
        }
    }
}