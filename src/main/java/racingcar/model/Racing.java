package racingcar.model;

import java.util.List;

public abstract class Racing {

    protected final List<RacingCar> racingCarList;
    protected final Integer totalLap;

    protected Racing(
            List<RacingCar> racingCarList,
            Integer totalLap
    ) {
        validate(racingCarList, totalLap);
        this.racingCarList = racingCarList.stream()
                .distinct()
                .toList();
        this.totalLap = totalLap;
    }

    public List<RacingCar> getRacingCarList() {
        return racingCarList;
    }

    public Integer getTotalLap() {
        return totalLap;
    }

    public abstract String determineWinner();

    public abstract void run();

    private void validate(
            List<RacingCar> racingCarList,
            Integer totalLap
    ) {
        if (racingCarList.isEmpty()) {
            throw new IllegalArgumentException("차가 존재하지 않습니다.");
        }

        if (totalLap <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1이상 이어야 합니다.");
        }
    }

}
