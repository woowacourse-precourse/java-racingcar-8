package racingcar;

public class InputParser {
    public String[] parseCarNames(String input) {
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
