package racingcar.adaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.helper.SystemInputTestHelper.restore;
import static racingcar.helper.SystemInputTestHelper.setInput;
import static racingcar.helper.SystemOutputTestHelper.finish;
import static racingcar.helper.SystemOutputTestHelper.output;
import static racingcar.helper.SystemOutputTestHelper.record;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.hexagon.application.RaceInitialization;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Turn;

public class ApplicationInputLineReaderTest {
    private ApplicationInputProvider provider;

    @BeforeEach
    void setUp() {
        record();

        InputLineReader inputLineReader = new InputLineReader();
        InputLineConverter<Names> namesConverter = new NamesConverter();
        InputLineConverter<Turn> turnConverter = new TurnConverter();

        provider = new ApplicationInputProvider(inputLineReader, namesConverter, turnConverter);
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
        provider.get();

        assertThat(output()).contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)\n");
        assertThat(output()).contains("시도할 횟수는 몇 회인가요?\n");

    }

    @Test
    void 입력을_읽는다() {
        setInput("John,Arya,Sansa", "5");

        RaceInitialization info = provider.get();

        assertThat(info.names()).containsExactly(new Name("John"), new Name("Arya"), new Name("Sansa"));
        assertThat(info.turn()).isEqualTo(new Turn(5));
    }

    @Test
    void 잘못된_숫자입력_오류() {
        setInput("John,Arya,Sansa", "?");

        assertThatThrownBy(provider::get)
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 빈이름_입력_오류() {
        setInput("John,Arya,", "?");

        assertThatThrownBy(provider::get)
                .isInstanceOf(IllegalArgumentException.class);
    }
}
