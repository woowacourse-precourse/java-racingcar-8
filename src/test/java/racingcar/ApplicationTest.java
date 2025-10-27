package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 기능_테스트_단독_우승() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 기능_테스트_공동_우승() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("pobi : -", "woni : -", "최종 우승자 : pobi, woni");
                },
                MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    void 기능_테스트_여러_라운드_진행() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "2");
                    assertThat(output()).contains(
                            "pobi : -", "woni : ",     // 1라운드 결과
                            "pobi : -", "woni : -",   // 2라운드 결과
                            "최종 우승자 : pobi, woni" // 최종 결과
                    );
                },
                MOVING_FORWARD, STOP, // 1라운드: pobi(전진), woni(멈춤)
                STOP, MOVING_FORWARD  // 2라운드: pobi(멈춤), woni(전진)
        );
    }

    @Test
    void 기능_테스트_모든_차가_멈춤() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("pobi : ", "woni : ", "최종 우승자 : pobi, woni");
                },
                STOP, STOP
        );
    }

    @Test
    void 기능_테스트_차가_한대일때() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi", "2");
                    assertThat(output()).contains(
                            "pobi : -",    // 1라운드
                            "pobi : --",   // 2라운드
                            "최종 우승자 : pobi"
                    );
                },
                MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    void 기능_테스트_이름_앞뒤_공백_제거_정상작동() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("  pobi  ,  woni  ", "1"); // Parser가 trim()으로 공백을 제거해야 함
                    assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 기능_테스트_이름이_숫자_포함_정상작동() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("car1,car2", "1");
                    assertThat(output()).contains("car1 : -", "car2 : ", "최종 우승자 : car1");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 기능_테스트_이름이_정확히_5자일때() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("abcde,fghij", "1");
                    assertThat(output()).contains("abcde : -", "fghij : ", "최종 우승자 : abcde");
                },
                MOVING_FORWARD, STOP
        );
    }

    @Test
    void 기능_테스트_시도횟수_앞에_0이_있을때() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "02");
                    assertThat(output()).contains("pobi : -", "woni : -", "최종 우승자 : pobi, woni");
                },
                MOVING_FORWARD, MOVING_FORWARD, // 1라운드
                STOP, STOP                      // 2라운드
        );
    }

    @Test
    void 예외_테스트_이름_5자_초과() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("poghjgjbi,javaji", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름이_빈값_연속_쉼표() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름이_공백() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi, ,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름에_특수문자() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni!", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_시도횟수가_숫자아님() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "a"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_시도횟수가_0() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_시도횟수가_음수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름_맨_앞이_쉼표() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",pobi,woni", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름_맨_뒤가_쉼표() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름이_쉼표만() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름에_내부공백() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,my car", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_시도횟수에_공백포함() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", " 3 "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_시도횟수가_소수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "1.5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_이름입력_없음() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_시도횟수입력_없음() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", " "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}

