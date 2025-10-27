package racingcar;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public List<String> parseCarName(String userInput) {
        var result = new ArrayList<String>();

        if (userInput.startsWith(",") || userInput.endsWith(",")) {
            throw new IllegalArgumentException(ErrorMessage.COMMA_IN_WRONG_PLACE);
        }

        String[] parsedInput = userInput.split(",");

        for (String carNameToken: parsedInput) {
            if (carNameToken.isEmpty())
                //,가 여러개 연속으로 있을 때 x는 빈칸
                throw new IllegalArgumentException(ErrorMessage.COMMAS_IN_A_ROW);
            if (carNameToken.isBlank())
                // 빈칸은 아니지만 띄어쓰기로 이뤄진 이름은 예외 처리
                throw new IllegalArgumentException(ErrorMessage.NAME_IS_BLANK);

            carNameToken = carNameToken.strip(); // 불필요한 빈칸 삭제
            if (carNameToken.length() > 5)
                throw new IllegalArgumentException(ErrorMessage.NAME_TOO_LONG);
            if (result.contains(carNameToken))
                throw new IllegalArgumentException(ErrorMessage.DUPLICATE_NAME);

            result.add(carNameToken);
        }

        return result;
    }

    public int parseRoundCount(String roundCountInput) {
        int result;
        try{
            result = Integer.parseInt(roundCountInput);
        } catch (Exception e) {
            throw new IllegalArgumentException("시도할 횟수로 정수를 입력해주세요");
        }

        if (result <= 0)
            throw new IllegalArgumentException("시도할 횟수는 양수인 정수만 가능합니다!");

        return result;
    }
}
