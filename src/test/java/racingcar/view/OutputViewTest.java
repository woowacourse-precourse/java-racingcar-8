package racingcar.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.controller.RaceResult;
import racingcar.controller.RacingGame;
import racingcar.controller.RacingGame.LapSnapshot;
import racingcar.controller.RacingGame.LapSnapshotGroup;

import static org.assertj.core.api.Assertions.assertThat;

public class OutputViewTest extends NsTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5, 7})
    @DisplayName("각 라운드 출력은 'carName : ---' 형식으로 찍혀야 하며, '-' 개수는 진행도(laps)와 동일하다")
    void print_rendersProgressBarPerCar(int validLaps) {

        List<LapSnapshotGroup> snapshotGroups = new ArrayList<>();
        List<String> carNames = List.of("alp", "bra", "cha", "del", "ech");
        for (int i = 0; i < validLaps; i++) {
            List<LapSnapshot> snapshots = new ArrayList<>();
            for (String carName : carNames) {
                snapshots.add(new LapSnapshot(carName, i + 1));
            }
            snapshotGroups.add(new LapSnapshotGroup(snapshots));
        }

        RaceResult result = new RaceResult(snapshotGroups, List.of());

        // When
        OutputView outputView = new OutputView();
        outputView.print(result);

        // Then
        String printed = output();

        for (String carName : carNames) {
            String expectedLine = carName + " : " + "-".repeat(validLaps);
            assertThat(printed)
                    .as("출력은 '%s' 형식의 진행도를 포함해야 한다", expectedLine)
                    .contains(carName + " : " + "-".repeat(validLaps));
        }
    }

    @Test
    @DisplayName("OutputView는 우승자 리스트를 쉼표로 연결해 '최종 우승자 : pobi,jun' 형식으로 출력한다")
    void print_formatsWinnersAsCommaSeparatedList() {
        // Given: timeline(dummy), 우승자 리스트만 준비
        List<RacingGame.LapSnapshotGroup> dummyTimeline = List.of(); // timeline 출력 필요 없음
        List<String> winners = List.of("alp", "bra", "cha", "del", "ech");
        RaceResult result = new RaceResult(dummyTimeline, winners);

        // When
        OutputView outputView = new OutputView();
        outputView.print(result);

        // Then
        assertThat(output())
                .as("우승자들은 쉼표로 연결된 하나의 라인으로 출력돼야 한다")
                .contains("최종 우승자 : " + String.join(", ", winners));
    }

    @Override
    protected void runMain() {

    }
}
