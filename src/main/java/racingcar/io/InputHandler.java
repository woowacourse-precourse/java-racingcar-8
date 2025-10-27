package racingcar.io;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import racingcar.domain.vo.AttemptCount;
import racingcar.domain.vo.Name;

public class InputHandler {

    private static final Pattern NAME_SPLIT_DELIMITER = Pattern.compile(",");

    public String readLine() {
        return Console.readLine();
    }

    public List<Name> parseNames() {
        String line = readLine();
        validInput(line);

        String[] tokens = NAME_SPLIT_DELIMITER.split(line);
        List<Name> names = new ArrayList<>();
        for (String token : tokens) {
            names.add(new Name(token));
        }
        return names;
    }

    public AttemptCount readAttemptCount() {
        String line = readLine();
        validInput(line);

        if (!line.matches("\\d+")) {
            throw new IllegalArgumentException("경주 횟수는 양의 정수여야 합니다.");
        }
        return new AttemptCount(Integer.parseInt(line));
    }

    public void validInput(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("입력이 비었습니다.");
        }
    }
}
