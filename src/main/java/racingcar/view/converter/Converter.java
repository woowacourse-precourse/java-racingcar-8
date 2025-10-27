package racingcar.view.converter;

public interface Converter<T, S> {

    T convert(S source);
}
