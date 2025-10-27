package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.Arrays;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class ApplicationAcceptanceTest extends NsTest {
    private static final int GO = 4;
    private static final int STOP = 3;

    @Test
    void 정상진행_시나리오1() {
        String names = "John,Arya,Sansa";
        String turn = "5";

        Integer[] moveSequence = {
                GO, STOP, GO,
                GO, STOP, GO,
                STOP, GO, STOP,
                GO, STOP, GO,
                GO, GO, STOP
        };

        String score = """
                John : ----
                Arya : --
                Sansa : ---""";

        String result = "최종 우승자 : John";

        successWith(names, turn, List.of(score, result), moveSequence);
    }

    @Test
    void 정상진행_시나리오2() {
        String names = "John,Arya,Sansa,Bran,Rob";
        String turn = "3";

        Integer[] moveSequence = {
                GO, STOP, GO, GO, GO,
                GO, STOP, GO, STOP, GO,
                STOP, GO, GO, GO, GO
        };

        String score = """
                John : --
                Arya : -
                Sansa : ---
                Bran : --
                Rob : --""";

        String result = "최종 우승자 : Sansa, Rob";

        successWith(names, turn, List.of(score, result), moveSequence);
    }

    @Test
    void 에러_잘못된_입력_시나리오() {
        List<String[]> inputs = List.of(
                new String[]{"John", "3", "이름이 2개미만"},
                new String[]{"John,Sansa,Bran,Rob,John", "3", "중복된 이름이 존재"},
                new String[]{"John,Sansa,Bran,Tyrion,Rob", "3", "5자 초과이름존재: Tyrion"},
                new String[]{"John,Sansa,Bran", "0", "차수를 0으로 지정"},
                new String[]{"John,Sansa,Bran", "A", "차수를 문자로 지정"},
                new String[]{"John,Sansa,Bran", "1.5", "차수를 소수로 지정"},
                new String[]{"John,Sansa,", "1", "마지막 구분자 빈문자열 추가"}
        );
        for (String[] input : inputs) {
            String names = input[0];
            String turn = input[1];
            errorWith(names, turn);
        }
    }

    private void successWith(String names, String turn, List<String> expectedOutput, Integer... numbers) {
        Executable test = () -> {
            run(names, turn);
            Assertions.assertThat(output()).contains(expectedOutput);
        };

        Integer firstNumber = numbers[0];
        Integer[] restNumber = Arrays.copyOfRange(numbers, 1, numbers.length);

        assertRandomNumberInRangeTest(test, firstNumber, restNumber);
    }

    private void errorWith(String names, String turn) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(names, turn))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
