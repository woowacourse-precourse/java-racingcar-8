package racingcar.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.util.exception.ValidatorException;

public final class StringUtils {

    private StringUtils() {
    }

    public static List<String> splitNames(String namesLine) {
        List<String> names = Arrays.stream(namesLine.split(","))
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .collect(Collectors.toList());

        return names;
    }

    public static int parseRounds(String roundsLine) {
        if (roundsLine == null) {
            throw new ValidatorException("시도 횟수는 필수입니다.");
        }

        int rounds;
        try {
            rounds = Integer.parseInt(roundsLine.trim());
        } catch (NumberFormatException e) {
            throw new ValidatorException("시도 횟수는 숫자여야 합니다.", e);
        }
        return rounds;
    }

    public static String formatStatusLine(String name, int position) {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" : ");
        for (int i = 0; i < position; i++) {
            sb.append("-");
        }
        return sb.toString();
    }
}
