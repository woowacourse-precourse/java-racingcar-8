package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.dto.RacingCars;
import racingcar.dto.SetupInput;
import racingcar.entity.RacingCar;
import racingcar.fixture.RacingFixture;
import racingcar.dto.RaceResult;
import racingcar.service.strategy.MoveStrategy;

class RacingServiceTest {

    private RacingService racingService;

    private RacingCar car1;
    private RacingCar car2;
    private RacingCar car3;
    private RacingCar car4;
    private RacingCars racingCars;

    @BeforeEach
    void setUp() {
        car1 = RacingCar.create(RacingFixture.CAR1_NAME);
        car2 = RacingCar.create(RacingFixture.CAR2_NAME);
        car3 = RacingCar.create(RacingFixture.CAR3_NAME);
        car4 = RacingCar.create(RacingFixture.CAR4_NAME);

        racingCars = RacingCars.create(List.of(car1, car2, car3, car4));

        Map<RacingCar, List<Boolean>> moveResultByRacingCar = Map.of(
            car1, RacingFixture.CAR1_MOVE,
            car2, RacingFixture.CAR2_MOVE,
            car3, RacingFixture.CAR3_MOVE,
            car4, RacingFixture.CAR4_MOVE
        );

        MoveStrategy strategy = new MockRandomMoveStrategy(moveResultByRacingCar);
        racingService = new RacingService(strategy);
    }

    @Test
    void 레이싱_결과가_정상적으로_반영됨() {
        // given
        SetupInput setupInput = SetupInput.create(RacingFixture.TRY_COUNT, racingCars);

        // when
        racingService.race(setupInput.tryCount(), setupInput.racingCars());

        // then
        assertThat(setupInput.racingCars().value())
            .extracting(RacingCar::getName, RacingCar::getMoveCount)
            .containsExactly(
                Tuple.tuple(RacingFixture.CAR1_NAME, getMoveCount(RacingFixture.CAR1_MOVE)),
                Tuple.tuple(RacingFixture.CAR2_NAME, getMoveCount(RacingFixture.CAR2_MOVE)),
                Tuple.tuple(RacingFixture.CAR3_NAME, getMoveCount(RacingFixture.CAR3_MOVE)),
                Tuple.tuple(RacingFixture.CAR4_NAME, getMoveCount(RacingFixture.CAR4_MOVE))
            );
    }

    @Test
    void 레이싱_우승자가_정상적으로_반영됨() {
        // given
        SetupInput setupInput = SetupInput.create(RacingFixture.TRY_COUNT, racingCars);

        // when
        RaceResult result = racingService.race(setupInput.tryCount(), setupInput.racingCars());

        // then
        List<String> winnerNames = result.winners().value().stream()
            .map(RacingCar::getName)
            .toList();
        assertThat(winnerNames).usingRecursiveComparison().isEqualTo(RacingFixture.WINNER_NAMES);
    }

    @Test
    void 레이싱_레이싱_기록이_정상적으로_기록됨() {
        // given
        SetupInput setupInput = SetupInput.create(RacingFixture.TRY_COUNT, racingCars);

        // when
        RaceResult result = racingService.race(setupInput.tryCount(), setupInput.racingCars());

        // then
        Map<RacingCar, List<Boolean>> roundHistory = result.roundHistory().value();

        assertThat(roundHistory)
            .hasSize(4)
            .containsEntry(car1, RacingFixture.CAR1_MOVE)
            .containsEntry(car2, RacingFixture.CAR2_MOVE)
            .containsEntry(car3, RacingFixture.CAR3_MOVE)
            .containsEntry(car4, RacingFixture.CAR4_MOVE);
    }

    private int getMoveCount(List<Boolean> moveHistory) {
        return Collections.frequency(moveHistory, Boolean.TRUE);
    }

}