package racingcar.interfaces.adapter.inbound.parse;

public interface Parser<T> {
    T parse(String data);
}
