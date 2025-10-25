package racingcar;

public class InputParser {
    public String[] parseCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }
        String[] names = input.split(",");
        for (String name : names) {
            validateName(name);
        }
        return names;
    }

    private void validateName(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("이름이 5글자 초과 되었습니다");
        }
    }
}
