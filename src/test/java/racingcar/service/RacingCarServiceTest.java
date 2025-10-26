package racingcar.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.repository.RaceHistory;
import racingcar.domain.Car;
import racingcar.generator.NumberGenerator;
import racingcar.generator.SuccessNumberGenerator;

class RacingCarServiceTest {

    private final NumberGenerator successGenerator = new SuccessNumberGenerator();
    private final RacingCarService racingCarService = new RacingCarService(successGenerator);

    @Test
    @DisplayName("성공 생성기 사용 시, 모든 Car는 시도 횟수만큼 이동하고 기록된다.")
    void startRace_successCase_allCarsMove() {
        List<String> carNames = List.of("pobi", "woni");
        int attempts = 3;

        RaceHistory history = racingCarService.startRace(carNames, attempts);

        assertEquals(attempts, history.getHistory().size());

        List<Car> finalCars = history.getHistory().getLast();
        assertEquals(2, finalCars.size());

        for (Car car : finalCars) {
            assertEquals(attempts, car.getPosition());
        }
    }

    @Test
    @DisplayName("경주 기록의 스냅샷은 라운드별로 올바른 상태를 기록해야 한다.")
    void startRace_historySnapshotRecordsCorrectStatePerRound() {
        List<String> carNames = List.of("pobi");
        int attempts = 2;

        RaceHistory history = racingCarService.startRace(carNames, attempts);

        List<List<Car>> allRounds = history.getHistory();

        assertEquals(1, allRounds.get(0).getFirst().getPosition(), "1라운드 후 위치는 1이어야 합니다.");
        assertEquals(2, allRounds.get(1).getFirst().getPosition(), "2라운드 후 위치는 2이어야 합니다.");
    }

}