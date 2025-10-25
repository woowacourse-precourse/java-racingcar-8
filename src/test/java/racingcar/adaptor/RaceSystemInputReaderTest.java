package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.helper.SystemInputTestHelper.restore;
import static racingcar.helper.SystemInputTestHelper.setInput;
import static racingcar.helper.SystemOutputTestHelper.finish;
import static racingcar.helper.SystemOutputTestHelper.output;
import static racingcar.helper.SystemOutputTestHelper.record;
import static racingcar.hexagon.domain.Name.of;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.application.RaceInitialization;
import racingcar.hexagon.domain.Round;

public class RaceSystemInputReaderTest {

    @BeforeEach
    void setUp() {
        record();
    }

    @AfterEach
    void tearDown() {
        restore();
        finish();
        Console.close();
    }

    @Test
    void 입력을_읽을때_설명표시() {
        setInput("John,Arya,Sansa", "5");

        RaceSystemInputReader reader = new RaceSystemInputReader();
        reader.getInit();

        assertThat(output()).contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)\n");
        assertThat(output()).contains("시도할 횟수는 몇 회인가요?\n");

    }

    @Test
    void 입력을_읽는다() {
        setInput("John,Arya,Sansa", "5");

        RaceSystemInputReader reader = new RaceSystemInputReader();
        RaceInitialization info = reader.getInit();

        assertThat(info.names()).containsExactly(of("John"), of("Arya"), of("Sansa"));
        assertThat(info.rounds()).satisfies(
                rounds -> assertThat(rounds.getTotalRound()).isEqualTo(Round.of(5)),
                rounds -> assertThat(rounds.getRoundCount()).isEqualTo(Round.ZERO)
        );
    }

    @Test
    void 잘못된_숫자입력_오류() {
        setInput("John,Arya,Sansa", "?");

        RaceSystemInputReader reader = new RaceSystemInputReader();

        assertThatThrownBy(reader::getInit)
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈이름_입력_오류() {
        setInput("John,Arya,", "?");

        RaceSystemInputReader reader = new RaceSystemInputReader();

        assertThatThrownBy(reader::getInit)
                .isInstanceOf(IllegalArgumentException.class);
    }
}
