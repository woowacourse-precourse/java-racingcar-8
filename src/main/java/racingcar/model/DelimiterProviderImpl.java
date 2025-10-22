package racingcar.model;

public class DelimiterProviderImpl implements DelimiterProvider {
    @Override
    public Delimiter nameDelimiter() {
        return Delimiter.COMMA;
    }
}
