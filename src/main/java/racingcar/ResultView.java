package racingcar;

import java.util.Arrays;
import java.util.stream.Collectors;

public final class ResultView {

    private ResultView() {}

    // 자동차 한 줄 포맷
    public static String formatCarLine(Car car) {
        String dashes = "-".repeat(car.getPosition());
        return car.getName() + " : " + dashes;
    }

    // 우승자 문구 포맷
    public static String formatWinners(String[] names) {
        String joined = Arrays.stream(names)
                .collect(Collectors.joining(", "));
        return "최종 우승자 : " + joined;
    }
}
