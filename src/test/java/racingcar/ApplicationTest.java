package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.*;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;
    private final RacingGame game = new RacingGame();

    @Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "1");
                    assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
                },
                MOVING_FORWARD, STOP);
    }

    @ParameterizedTest
    @ValueSource(ints = { 0, 1, 2, 3 })
    void 랜덤값_3이하_미이동(int n) {
        assertThat(game.canMove(n)).isFalse();
    }

    @ParameterizedTest
    @ValueSource(ints = { 4, 5, 6, 7, 8, 9 })
    void 랜덤값_4이상_이동(int n) {
        assertThat(game.canMove(n)).isTrue();
    }

    @Test
    void 이름_5자_이하_OK() {
        assertThat(Car.of("pobi").name()).isEqualTo("pobi");
        assertThat(Car.of("abcde").name()).isEqualTo("abcde");
    }

    @Test
    void 이름_6자_이상_예외() {
        assertThatThrownBy(() -> Car.of("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도횟수_양의정수_아니면_예외() {
        assertThatThrownBy(() -> TryCount.parse("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TryCount.parse("-1"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TryCount.parse("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 최대_이동거리_동점은_모두_우승자() {
        Cars cars = Cars.from("pobi,woni,jun");
        // pobi, jun 3칸 / woni 2칸
        cars.asList().forEach(c -> {
            if (c.name().equals("pobi") || c.name().equals("jun")) {
                c.move();
                c.move();
                c.move();
            }
            if (c.name().equals("woni")) {
                c.move();
                c.move();
            }
        });
        assertThat(cars.winnerNamesCsv()).isEqualTo("pobi, jun");
    }

    @Test
    void 잘못된_이름_입력_예외_전파() {
        // runException("pobi,javaji", "1") 과 유사한 흐름이라고 가정
        assertThatThrownBy(() -> {
            Cars.from("pobi,javaji"); // javaji 길이 6 → 예외
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() -> assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class));
    }

    void 통합_세대_세라운드_공동우승() {
        // 라운드당 자동차 수(3)만큼 난수가 소비됨: 총 3라운드 × 3대 = 9개
        // R1: pobi=4(이동), woni=3(정지), jun=5(이동)
        // R2: pobi=4(이동), woni=4(이동), jun=2(정지)
        // R3: pobi=1(정지), woni=3(정지), jun=7(이동)
        // 최종: pobi=2, woni=1, jun=2 → "pobi, jun"
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni,jun", "3");
                    String out = output();
                    assertThat(out).contains("실행 결과");
                    assertThat(out).contains("최종 우승자 : pobi, jun");
                    // 우승자들이 실제로 2칸 이상 이동한 흔적(--)이 존재하는지 가볍게 확인
                    assertThat(out).contains("pobi : --");
                    assertThat(out).contains("jun : --");
                },
                4, 3, 5,
                4, 4, 2,
                1, 3, 7
        );
    }

    @Test
    void 통합_두대_두라운드_모두우승() {
        // 두 대, 두 라운드 모두 이동 → 동점
        // 소비 난수: 2라운드 × 2대 = 4개
        assertRandomNumberInRangeTest(
                () -> {
                    run("pobi,woni", "2");
                    assertThat(output()).contains("최종 우승자 : pobi, woni");
                },
                4, 4,
                5, 7
        );
    }

    @Test
    void 통합_잘못된_시도횟수_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void CSV_양끝공백_트리밍_정상() {
        Cars cars = Cars.from("  pobi ,  woni , jun  ");
        assertThat(cars.asList())
                .extracting(Car::name)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    void CSV_빈토큰_예외() {
        // ",," 같은 빈 토큰이 섞여 있으면 예외여야 함
        assertThatThrownBy(() -> Cars.from("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @ParameterizedTest(name = "정상 파싱: \"{0}\" -> {1}")
    @org.junit.jupiter.params.provider.CsvSource({
            "1,1",
            "5,5",
            "007,7"
    })
    void 시도횟수_정상_파싱(String raw, int expected) {
        assertThat(TryCount.parse(raw)).isEqualTo(expected);
    }

    @ParameterizedTest(name = "잘못된 시도횟수: \"{0}\" -> 예외")
    @ValueSource(strings = {"0", "-1", "abc", "12a", " "})
    void 시도횟수_비정상_예외(String bad) {
        assertThatThrownBy(() -> TryCount.parse(bad))
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    void 우승자_단독() {
        Cars cars = Cars.from("pobi,woni,jun");
        for (Car c : cars.asList()) {
            if (c.name().equals("pobi")) { c.move(); c.move(); c.move(); } // 3
            if (c.name().equals("woni")) { c.move(); }                      // 1
            if (c.name().equals("jun"))  { c.move(); c.move(); }            // 2
        }
        assertThat(cars.winnerNamesCsv()).isEqualTo("pobi");
    }

    @Test
    void 우승자_전원동점() {
        Cars cars = Cars.from("pobi,woni,jun");
        cars.asList().forEach(Car::move); // 모두 1칸
        assertThat(cars.winnerNamesCsv()).isEqualTo("pobi, woni, jun");
    }

    @Override
    public void runMain() {
        Application.main(new String[] {});
    }
}
