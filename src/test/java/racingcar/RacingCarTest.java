package racingcar;


import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class RacingCarTest extends NsTest {

    @Test
    void 다섯글자_이상의_이름에_예외를_던진다() {
        //given
        String[] longNames = new String[3];
        for (int i = 0; i < 3; i++) {
            longNames[i] = "qwerty";
        }

        assertThatThrownBy(() -> StringParser.parseCarNames(longNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Name Is Longer Than 5");
    }

    @Test
    void 정해진_수_이상의_차_이름에_예외를_던진다() {
        // given
        String[] tooManyNames = new String[101];
        for (int i = 0; i < 101; i++) {
            tooManyNames[i] = "qwert";
        }

        // when & then
        assertThatThrownBy(() -> StringParser.parseCarNames(tooManyNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Too Much Input Names(More Than 100)");
    }

    @Test
    void 시도횟수가_음수인_경우_예외를_던진다() {
        assertThatThrownBy(() -> StringParser.parseRoundNumber("-4"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid Number");
    }

    @Test
    void 시도횟수가_Integer_최대치보다_크거나_같을_경우_예외를_던진다() {
        assertThatThrownBy(() -> StringParser.parseRoundNumber(String.valueOf(Integer.MAX_VALUE)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid Number");
    }

    @Test
    void 가장_많이_전진한_차의_이름이_리스트에_등록된다() {
        RacingPlayer player = new RacingPlayer(List.of("pobi", "woni", "jun"), 2);

        HashMap<CarKey, Integer> map = player.raceAndSaveResult();
        map.put(new CarKey("pobi", 1), 1);
        map.put(new CarKey("pobi", 2), 0);
        map.put(new CarKey("woni", 1), 0);
        map.put(new CarKey("woni", 2), 0);
        map.put(new CarKey("jun", 1), 1);
        map.put(new CarKey("jun", 2), 2);

        List<String> winners = player.calculateTotalScores();

        assertThat(winners.get(0)).isEqualTo("jun");
    }

    @Test
    void 공동_우승자가_모두_출력된다() {
        RacingPlayer player = new RacingPlayer(List.of("pobi", "woni", "jun"), 2);

        HashMap<CarKey, Integer> map = player.raceAndSaveResult();
        map.put(new CarKey("pobi", 1), 1);
        map.put(new CarKey("pobi", 2), 1);
        map.put(new CarKey("woni", 1), 0);
        map.put(new CarKey("woni", 2), 0);
        map.put(new CarKey("jun", 1), 1);
        map.put(new CarKey("jun", 2), 1);

        List<String> winners = player.calculateTotalScores();
        ConsolePrinter.printWinners(winners);

        assertThat(output()).contains("jun");
        assertThat(output()).contains("pobi");
    }

    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }
}
