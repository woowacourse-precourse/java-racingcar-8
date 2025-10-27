package racingcar.util.reader;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.reader.dto.RacingInputDto;

public class Reader {

    public RacingInputDto readRacingSetup() {
        return new RacingInputDto(
                readCarNames(),
                readAttemptCount()
        );
    }

    private String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return readInput();
    }

    private String readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");

        String input = readInput();
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        return input;
    }

    private String readInput() {
        String input = Console.readLine();
        if (input.isBlank()) {
            throw new IllegalArgumentException("빈 문자열입니다.");
        }

        return input;
    }

}
