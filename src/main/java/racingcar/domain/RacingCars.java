package racingcar.domain;

import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * 자동차 리스트 일급 컬렉션
 */
public final class RacingCars {

    private final List<RacingCar> racingCars;

    public RacingCars(List<String> names) {
        this.racingCars = names.stream()
                .map(RacingCar::new)
                .toList();
    }

    /**
     * BooleanSupplier를 통해 자동차별로 랜덤 이동하는 메서드
     *
     * @param canMove
     */
    public void move(BooleanSupplier canMove) {
        for (RacingCar racingCar : racingCars) {
            if (canMove.getAsBoolean()) {
                racingCar.move();
            }
        }
    }

    /**
     * 가장 많이 이동한 위치를 반환하는 메서드
     *
     * @return
     */
    private int getMaxPosition() {
        return racingCars.stream()
                .mapToInt(RacingCar::getPosition)
                .max()
                .orElse(0);
    }

    /**
     * 우승한 자동차들을 리스트로 반환하는 메서드
     *
     * @return
     */
    public List<String> getWinners() {
        return racingCars.stream()
                .filter(racingCar -> racingCar.getPosition() == getMaxPosition())
                .map(RacingCar::getName)
                .toList();
    }

    /**
     * 일급 컬렉션의 필드를 방어적 복사로 제공하는 메서드
     *
     * @return
     */
    public List<RacingCar> snapshot() {
        return racingCars.stream()
                .map(RacingCar::new)
                .toList();
    }
}
