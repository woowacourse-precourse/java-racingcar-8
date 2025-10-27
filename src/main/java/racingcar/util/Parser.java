package racingcar.util;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private static final String DELIMITERS = ",";
    private static final String MSG_PARSE_INT = "INT 변환 중 오류가 발생했습니다.";
    private static final String MSG_ONE_OR_MORE = "시도 횟수는 1 이상의 양수 입력만 가능합니다.";

    private Parser() {}

    public static List<String> parseInput(String rawInput) {
        Validator.validateEmpty(rawInput);

        String[] names = rawInput.split(DELIMITERS, -1);
        List<String> trimmedAndValidateNames = new ArrayList<>();

        for (String name : names) {
            String trimmedName = name.trim();
            Validator.validateCarName(trimmedName);
            trimmedAndValidateNames.add(trimmedName);
        }
        return List.copyOf(trimmedAndValidateNames);
    }

    public static int parseTryNumber(String tryNum) {
        int tryNumber;
        Validator.validateTryNumber(tryNum);
        try {
            tryNumber = Integer.parseInt(tryNum);
        } catch (Exception e) {
            throw new IllegalArgumentException(MSG_PARSE_INT);
        }
        if (tryNumber <= 0) {
            throw new IllegalArgumentException(MSG_ONE_OR_MORE);
        }
        return tryNumber;
    }
}
