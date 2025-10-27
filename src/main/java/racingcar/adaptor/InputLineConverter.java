package racingcar.adaptor;

public interface InputLineConverter<T> {
    T convert(InputLine inputLine);
}