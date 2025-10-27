package racingcar.input;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 입력 클래스
 * 입력을 받고 검증합니다.
 * @param carNames 자동차 이름 리스트
 * @param round 라운드 횟수
 */
public record Input(List<String> carNames, int round) {
    private static final Pattern CAR_NAMES_PATTERN = Pattern.compile("^[a-zA-Z0-9가-힣,]+$");

    /**
     * 입력과정을 오케스트레이션하는 정적 팩토리 메서드입니다.
     * @return Input 입력 클래스
     */
    public static Input inputProcess(Reader reader) {
        String carNamesInput = reader.readCarNames();
        validateCarNamesFormat(carNamesInput);
        List<String> parsedCarNames = parseCarNames(carNamesInput);
        validateCarNames(parsedCarNames);
        String roundInput = reader.readRound();
        int round = validateRound(roundInput);
        return new Input(parsedCarNames, round);
    }

    /**
     * XSS를 방지하기 위해 정규식을 이용하여 입력 값이 한글, 숫자, 영문, 쉼표로만 이루어져있는지 검증합니다.
     * @param input 자동차 입력 값
     */
    private static void validateCarNamesFormat(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }
        if (!CAR_NAMES_PATTERN.matcher(input).matches()) {
            throw new IllegalArgumentException("한글, 영문, 숫자, 쉼표만 입력 가능합니다.");
        }
    }

    /**
     * 자동차 입력 값을 파싱합니다.
     * @param input 자동차 입력 값
     * @return 자동차 이름 리스트
     */
    private static List<String> parseCarNames(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }

    /**
     * 자동차 개수와 이름 길이를 검증합니다.
     * @param carNames 자동차 입력 리스트
     */
    private static void validateCarNames(List<String> carNames) {
        final int MAX_CAR_COUNT = 10; // 최대 허용되는 자동차 개수

        if (carNames.size() > MAX_CAR_COUNT) {
            throw new IllegalArgumentException("자동차는 최대 " + MAX_CAR_COUNT + "대까지 입력 가능합니다.");
        }

        for (String carName : carNames) {
            if (carName.isEmpty() || carName.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1 ~ 5글자여야 합니다.");
            }
        }
    }

    /**
     * 횟수 입력의 1~10의 자연수인지 숫자 형태인지 검증합니다.
     * @param roundInput 횟수 입력 값
     * @return round int형태의 횟수
     */
    private static int validateRound(String roundInput) {
        final int MAX_ROUND = 10;
        final int round;

        try {
            round = Integer.parseInt(roundInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("횟수는 숫자로 입력해야 합니다.");
        }

        if (round < 1 || round > MAX_ROUND) {
            throw new IllegalArgumentException("횟수는 1 ~ " + MAX_ROUND + " 사이의 자연수로 입력해야 합니다.");
        }
        return round;
    }
}
