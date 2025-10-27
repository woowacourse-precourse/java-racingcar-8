package racingcar.application.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class RaceResultDtoTest {

    @Test
    void 필수_정보를_가지고_있다() {
        CarStatusDto status1 = new CarStatusDto("pobi", 1);
        CarStatusDto status2 = new CarStatusDto("wooni", 0);
        RaceResultDto dto = new RaceResultDto(List.of(List.of(status1, status2)), List.of("pobi"));

        assertThat(dto.roundsStatus()).hasSize(1);
        assertThat(dto.roundsStatus().get(0)).hasSize(2);
        assertThat(dto.winners()).containsExactly("pobi");
    }
}
