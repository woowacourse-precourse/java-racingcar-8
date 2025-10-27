package racingcar.adaptor;

import racingcar.hexagon.domain.Turn;

public class TurnConverter implements InputLineConverter<Turn> {
    @Override
    public Turn convert(InputLine line) {
        String value = line.value();
        long number = parse(value);
        return new Turn(number);
    }

    private long parse(String string) {
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수만 입력 가능합니다", e);
        }
    }
}
