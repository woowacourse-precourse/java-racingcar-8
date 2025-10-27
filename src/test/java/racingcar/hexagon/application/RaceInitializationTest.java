package racingcar.hexagon.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Turn;

class RaceInitializationTest {

    @Test
    void 생성성공() {
        Names names = new Names().add(new Name("John")).add(new Name("Arya"));
        Turn turn = new Turn(3);
        RaceInitialization init = new RaceInitialization(names, turn);

        assertThat(init.names()).isEqualTo(names);
        assertThat(init.turn()).isEqualTo(turn);
    }

    @Test
    void 잘못된차수_오류() {
        Names names = new Names().add(new Name("John")).add(new Name("Arya"));
        Turn turn = new Turn(0);

        assertThatThrownBy(() -> new RaceInitialization(names, turn))
                .isInstanceOf(IllegalArgumentException.class);
    }

}