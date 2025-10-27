package racingcar.domain;

public final class RacingRound {

    private RacingRound() {
    }

    public static void play(final Cars cars,
                            final RandomNumberSupplier supplier,
                            final MovePolicy policy) {
        for (Car car : cars.values()) {
            int value = supplier.next0to9();
            if (policy.canMove(value)) {
                car.move();
            }
        }
    }
}