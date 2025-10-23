package racingcar.model.delimiter;

public class DelimiterProviderImpl implements DelimiterProvider {
    @Override
    public Delimiter carNameDelimiter() {
        return Delimiter.COMMA;
    }

    @Override
    public Delimiter winnerNameDelimiter() {
        return Delimiter.COMMA_SPACE;
    }
}
