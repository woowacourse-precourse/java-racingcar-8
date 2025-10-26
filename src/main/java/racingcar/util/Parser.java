package racingcar.util;

import java.util.Arrays;
import java.util.List;

public class Parser {
    public static List<String> splitByComma(String inputText){
        return Arrays.stream(inputText.split(","))
                .toList();
    }

    public static int parseToInteger(String inputText){
        try{
            int number = Integer.parseInt(inputText);
            validateNumber(number);
            return number;
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("숫자만 들어올 수 있습니다.");
        }
    }

    private static void validateNumber(int number){
        if(number < 0) {
            throw new IllegalArgumentException("음수는 불가능 합니다.");
        }
    }
}
