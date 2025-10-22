package racingcar.model.input;

public class DelimiterProviderImpl implements DelimiterProvider {
    @Override
    public Delimiter nameDelimiter() {
        return Delimiter.COMMA;
    }
}
