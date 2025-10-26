package racingcar.controller;

import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import racingcar.controller.dto.RaceResult;
import racingcar.domain.Car;
import racingcar.domain.Engine;
import racingcar.dto.LapSnapshot;
import racingcar.dto.LapSnapshotGroup;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class RaceDirectorTest {
    private static final Engine ALWAYS_MOVE_ENGINE = () -> true;

    @ParameterizedTest
    @CsvSource(value = {"5, 1", "7, 1", "3, 5", "5, 3", "7, 10", "10, 7"})
    @DisplayName("자동차, 시도횟수, 트랙길이를 받아 레이스를 수행하고 RaceResult를 반환한다")
    void RaceResult_withTimelineAndWinners(int validAttempts, int validTrackLength) {
        // Given: 항상 이동하는 자동차 준비
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("alp", ALWAYS_MOVE_ENGINE));
        cars.add(new Car("bra", ALWAYS_MOVE_ENGINE));
        cars.add(new Car("cha", ALWAYS_MOVE_ENGINE));

        RaceDirector director = new RaceDirector();

        // When: 디렉터 레이스 실행
        RaceResult result = director.runRace(cars, validAttempts, validTrackLength);

        // Then
        assertThat(result)
                .as("RaceResult가 null이 아니고 반환된다")
                .isNotNull();

        assertThat(result.timeline())
                .as("라운드별 기록 수는 시도 횟수와 같아야 한다")
                .hasSize(validAttempts);

        LapSnapshotGroup firstRound = result.timeline().getFirst();
        assertThat(firstRound.snapshots())
                .as("스냅샷 안에는 각 참가자의 상태가 기록돼야 한다")
                .extracting(LapSnapshot::carName)
                .containsExactly("alp", "bra", "cha");

        List<String> winners = result.winners();
        assertThat(winners)
                .as("최종 우승자 목록은 비어 있으면 안 된다")
                .isNotEmpty();

        assertThat(winners)
                .as("항상 전진하는 엔진으로 같은 조건이므로 공동 우승이어야 한다")
                .containsExactly("alp", "bra", "cha");
    }
}
