package racingcar.hexagon.domain;

public interface Vehicle<T extends Vehicle<T>> {
    T move();

    T stop();
}
