package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest extends NsTest {

    @Test
    void Cars_객체로_게임을_생성한다() {
        // given
        Cars cars = new Cars(List.of("pobi", "woni"));

        // when
        RacingGame game = new RacingGame(cars);

        // then
        assertThat(game.getCars()).isNotNull();
        assertThat(game.getCars().getCars()).hasSize(2);
    }

    @Test
    void 랜덤값이_4_이상이면_전진한다() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    Cars cars = new Cars(List.of("pobi", "woni"));
                    RacingGame game = new RacingGame(cars);

                    // when
                    game.playRound();

                    // then
                    List<Car> carList = game.getCars().getCars();
                    assertThat(carList.get(0).getPosition()).isEqualTo(1);
                    assertThat(carList.get(1).getPosition()).isEqualTo(0);
                },
                4, 3  // pobi는 4(전진), woni는 3(정지)
        );
    }

    @Test
    void 랜덤값이_정확히_4일_때_전진한다() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    Cars cars = new Cars(List.of("pobi", "woni"));
                    RacingGame game = new RacingGame(cars);

                    // when
                    game.playRound();

                    // then
                    assertThat(game.getCars().getCars().get(0).getPosition()).isEqualTo(1);
                },
                4  // 경계값: 정확히 4
        );
    }

    @Test
    void 랜덤값이_4_미만이면_정지한다() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    Cars cars = new Cars(List.of("pobi", "woni"));
                    RacingGame game = new RacingGame(cars);

                    // when
                    game.playRound();

                    // then
                    List<Car> carList = game.getCars().getCars();
                    assertThat(carList.get(0).getPosition()).isEqualTo(0);
                    assertThat(carList.get(1).getPosition()).isEqualTo(0);
                },
                3, 2  // 모두 4 미만 (정지)
        );
    }

    @Test
    void 모든_자동차가_전진할_수_있다() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    Cars cars = new Cars(List.of("pobi", "woni", "jun"));
                    RacingGame game = new RacingGame(cars);

                    // when
                    game.playRound();

                    // then
                    List<Car> carList = game.getCars().getCars();
                    assertThat(carList.get(0).getPosition()).isEqualTo(1);
                    assertThat(carList.get(1).getPosition()).isEqualTo(1);
                    assertThat(carList.get(2).getPosition()).isEqualTo(1);
                },
                4, 5, 9  // 모두 4 이상 (전진)
        );
    }

    @Test
    void 여러_라운드를_진행할_수_있다() {
        assertRandomNumberInRangeTest(
                () -> {
                    // given
                    Cars cars = new Cars(List.of("pobi", "woni"));
                    RacingGame game = new RacingGame(cars);

                    // when
                    game.playRound();
                    game.playRound();
                    game.playRound();

                    // then
                    List<Car> carList = game.getCars().getCars();
                    assertThat(carList.get(0).getPosition()).isEqualTo(3);
                    assertThat(carList.get(1).getPosition()).isEqualTo(0);
                },
                4, 3,  // 1라운드: pobi 전진, woni 정지
                5, 2,  // 2라운드: pobi 전진, woni 정지
                9, 1   // 3라운드: pobi 전진, woni 정지
        );
    }

    @Override
    protected void runMain() {
        // ApplicationTest에서 사용
    }
}