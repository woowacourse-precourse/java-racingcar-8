package racingcar.application.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class CarStatusDtoTest {

    @Test
    void 필수_정보를_가지고_있다() {
        CarStatusDto dto = new CarStatusDto("pobi", 3);

        assertThat(dto.name()).isEqualTo("pobi");
        assertThat(dto.position()).isEqualTo(3);
    }
}
