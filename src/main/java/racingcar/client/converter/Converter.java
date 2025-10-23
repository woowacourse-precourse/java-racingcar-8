package racingcar.client.converter;

public interface Converter<T, S> {

    T convert(S source);
}
