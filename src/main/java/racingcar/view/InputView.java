package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.Objects;
import racingcar.controller.RaceRequest;

public class InputView {
    // Constants
    private static final int DEFAULT_TRACK_LENGTH = 1;

    // Public methods
    public RaceRequest askRaceRequest() {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames =  Objects.requireNonNull(Console.readLine());


        System.out.println("시도할 횟수는 몇 회인가요?");
        String rawAttempts =  Objects.requireNonNull(Console.readLine());

        String[] carNames = Arrays.stream(rawNames.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);


        if (carNames.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 최소 1개 이상이어야 합니다.");
        }

        int attempts = InputValidator.parsePositiveIntOrThrow(
                rawAttempts,
                "시도 횟수는 1 이상의 정수여야 합니다."
        );

        return new RaceRequest(carNames,attempts, DEFAULT_TRACK_LENGTH);
    }
}
