package racingcar.domain;

import racingcar.domain.dto.CarStatusDto;

public class RacingCar implements Comparable<RacingCar> {

    private final CarName carName;

    private Position position;

    public RacingCar(String carName) {
        this.carName = new CarName(carName);
        this.position = new Position(0);
    }

    public void move(int value) {
        if (isMoveable(value)) {
            this.position = this.position.move();
        }
    }

    public CarStatusDto getCarStatusDto() {
        return new CarStatusDto(this.carName.carName(), this.position.position());
    }

    String getName() {
        return this.carName.carName();
    }

    Position getPosition() {
        return this.position;
    }

    boolean isSamePosition(Position winnerPosition) {
        return this.position.equals(winnerPosition);
    }

    @Override
    public int compareTo(RacingCar other) {
        return this.position.compareTo(other.position);
    }

    private boolean isMoveable(int value) {
        return value >= 4;
    }
}
