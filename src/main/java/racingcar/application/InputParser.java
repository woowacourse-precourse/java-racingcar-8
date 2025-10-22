package racingcar.application;

import racingcar.application.provided.InputParserUseCase;
import racingcar.domain.RacingTrack;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputParser implements InputParserUseCase {

    public RacingTrack parse(String carNamesInput, String tryNumberInput) {
        List<String> carNames = parseCarNames(carNamesInput);
        Integer tryNumber = parseNumber(tryNumberInput);
        // RacingTrack의 팩토리 메서드에서 carNames를 받아서 List<Car>로 변환해서 저장해야 함.
        RacingTrack racingTrack = new RacingTrack();
        return  racingTrack;
    }

    private List<String> parseCarNames(String carNamesInput) {
        if (carNamesInput == null) {
            throw new IllegalArgumentException("입력값이 null입니다.");
        }

        return Arrays.stream(carNamesInput.split(","))
                .map(String::trim)
                .peek(this::validatePart)
                .collect(Collectors.toList());
    }

    private void validatePart(String s) {
        if (s.isEmpty()) {
            throw new IllegalArgumentException("빈 문자열이 포함되어 있습니다.");
        }

        if (s.length() > 5) {
            throw new IllegalArgumentException("문자열 '" + s + "'의 길이가 5자를 초과합니다.");
        }

        if (s.matches(".*[\\n\\r\\t].*")) {
            throw new IllegalArgumentException("문자열 '" + s + "'에 개행 문자가 포함되어 있습니다.");
        }
    }

    private Integer parseNumber(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값이 비어있습니다.");
        }

        String trimmed = input.trim();

        // 숫자 외의 문자가 있는지 확인
        if (!trimmed.matches("\\d+")) {  // 정규식: 하나 이상의 숫자만 허용
            throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다: " + input);
        }

        Integer value = Integer.parseInt(trimmed);

        // 0인 경우 예외
        if (value == 0) {
            throw new IllegalArgumentException("값이 0인 경우는 허용되지 않습니다.");
        }

        return value;
    }
}
