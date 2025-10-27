package racingcar.domain;

public record TurnSnapshot(
    int turn,
    Car car,
    int currentDistance
) {
}
