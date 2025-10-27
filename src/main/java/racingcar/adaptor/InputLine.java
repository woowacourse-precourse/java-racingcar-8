package racingcar.adaptor;

public record InputLine(
        String value
) {
    public InputLine {
        if (value == null) {
            throw new IllegalArgumentException("입력 줄은 null 일수 없습니다");
        }
    }
}
