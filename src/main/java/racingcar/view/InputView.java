package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import racingcar.validator.RoundNumberValidator;

public class InputView {

    private static final String NAME_INPUT_DIALOGUE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    private static final String ROUND_INPUT_DIALOGUE = "시도할 횟수는 몇 회인가요?";

    private InputView() {
    }

    public static List<String> getParticipantsNames() {
        System.out.println(NAME_INPUT_DIALOGUE);
        var participantsNames = Console.readLine();
        return Arrays.stream(participantsNames.split(","))
            .map(String::trim)
            .filter(name -> !name.isEmpty())
            .toList();
    }

    public static Integer getRoundNumber() {
        System.out.println(ROUND_INPUT_DIALOGUE);
        String inputRoundNumber = Console.readLine().trim();
        RoundNumberValidator.validate(inputRoundNumber);
        return Integer.parseInt(inputRoundNumber);

    }
}
