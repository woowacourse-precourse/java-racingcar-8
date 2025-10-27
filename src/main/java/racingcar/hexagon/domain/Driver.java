package racingcar.hexagon.domain;

@FunctionalInterface
public interface Driver {
    <T extends Vehicle<T>> T drive(T vehicle);
}