package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.hexagon.domain.Name.of;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import racingcar.helper.SystemInputTestHelper;
import racingcar.hexagon.application.RaceInitialization;
import racingcar.hexagon.domain.Round;

public class SystemInputReaderTest {

    @AfterEach
    void tearDown() {
        SystemInputTestHelper.restore();
        Console.close();
    }

    @Test
    void 입력을_읽는다() {
        SystemInputTestHelper.setInput("John,Arya,Sansa", "5");

        SystemInputReader reader = new SystemInputReader();
        RaceInitialization info = reader.read();

        assertThat(info.names()).containsExactly(of("John"), of("Arya"), of("Sansa"));
        assertThat(info.rounds()).satisfies(
                rounds -> assertThat(rounds.getTotalRound()).isEqualTo(Round.of(5)),
                rounds -> assertThat(rounds.getRoundCount()).isEqualTo(Round.ZERO)
        );
    }

    @Test
    void 잘못된_숫자입력() {
        SystemInputTestHelper.setInput("John,Arya,Sansa", "?");

        SystemInputReader reader = new SystemInputReader();

        assertThatThrownBy(reader::read)
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 잘못된_빈이름_입력() {
        SystemInputTestHelper.setInput("John,Arya,", "?");

        SystemInputReader reader = new SystemInputReader();

        assertThatThrownBy(reader::read)
                .isInstanceOf(IllegalArgumentException.class);
    }
}
