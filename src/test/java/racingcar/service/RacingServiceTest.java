package racingcar.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.common.policy.MovePolicy;
import racingcar.model.Race;
import racingcar.snapshot.CarStatus;
import racingcar.snapshot.WinnerList;

public class RacingServiceTest {

    static final class AlwaysMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return true;
        }
    }

    static final class NeverMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return false;
        }
    }

    private final RacingService service = new RacingService();

    @Test
    @DisplayName("쉼표 구분 입력을 파싱하여 Race를 생성한다(양수 라운드)")
    void createRace_parses_and_constructs() {
        Race race = service.createRace("pobi, woni , jun", "3");
        assertThat(service.hasNextRound(race)).isTrue();
        assertThat(service.getCurrentRaceStatus(race).statuses()).hasSize(3);
    }

    @Test
    @DisplayName("라운드 루프 진행 후 winners 반환")
    void round_loop_and_winners() {
        Race race = service.createRace("a,b", "2");

        while (service.hasNextRound(race)) {
            service.proceedOneRound(race, new AlwaysMoves());
        }

        WinnerList winners = service.getWinners(race);
        assertThat(winners.names()).containsExactlyInAnyOrder("a", "b");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    @DisplayName("이름 입력이 비어 있으면 예외")
    void createRace_blank_names_throws(String rawNames) {
        assertThatThrownBy(() -> service.createRace(rawNames, "1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("파싱 결과가 빈 리스트면 예외(모두 빈 요소)")
    void createRace_parsed_empty_throws() {
        assertThatThrownBy(() -> service.createRace(" , , , ", "1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "abc", "1.5", " +3 ", " "})
    @DisplayName("라운드 입력이 양의 정수가 아니면 예외")
    void createRace_invalid_rounds_throws(String rawRounds) {
        assertThatThrownBy(() -> service.createRace("a,b", rawRounds))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("proceedOneRound 호출 시 라운드 감소 및 정책 적용")
    void proceed_decrements_and_applies_policy() {
        Race race = service.createRace("a,b", "2");

        service.proceedOneRound(race, new AlwaysMoves());
        assertThat(service.hasNextRound(race)).isTrue();
        assertThat(service.getCurrentRaceStatus(race).statuses())
                .extracting(CarStatus::position)
                .containsExactly(1, 1);

        service.proceedOneRound(race, new NeverMoves());
        assertThat(service.hasNextRound(race)).isFalse();
        assertThat(service.getCurrentRaceStatus(race).statuses())
                .extracting(CarStatus::position)
                .containsExactly(1, 1);
    }

    @Test
    @DisplayName("이름이 중복되면 예외")
    void duplicate_names_throw() {
        assertThatThrownBy(() -> service.createRace("pobi,pobi", "1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("모든 참가자가 멈추면 우승자는 모두 동률(0)")
    void winners_all_stopped_tie_on_zero() {
        Race race = service.createRace("x,y,z", "1");
        service.proceedOneRound(race, new NeverMoves());

        WinnerList winners = service.getWinners(race);
        assertThat(winners.names()).containsExactlyInAnyOrder("x", "y", "z");
    }

    @Test
    @DisplayName("이름 파싱: 공백/연속 구분자를 정제 후 참가자 생성")
    void createRace_name_parsing_pipeline() {
        Race race = service.createRace("  pobi , , jun, woni,,", "1");
        assertThat(service.getCurrentRaceStatus(race).statuses())
                .extracting(CarStatus::name)
                .containsExactly("pobi", "jun", "woni");
    }
}
