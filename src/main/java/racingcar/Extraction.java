package racingcar;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Extraction {
    public static String[] extract(String userInput, String delimiter) {

        // 빈 문자열 입력시 IAE 발생후 종료
        if (userInput == null || userInput.isEmpty()) {
            throw new IllegalArgumentException("경주할 자동차 이름이 입력되지 않았습니다.");
        }

        // 입력 문자열에서 자동차 이름 추출

        else if (userInput.matches("^[" + delimiter + "a-zA-Z" + " " + "]+$")) {
            String noSpaceInput = userInput.replace(" ","");
            return noSpaceInput.split("[" + delimiter + "]");
        }

        // 잘못된 값 입력시 IAE 발생후 종료

        else {
            throw new IllegalArgumentException("잘못된 값이 입력되었습니다.");

        }
    }


}

