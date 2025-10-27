package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;

import java.util.ArrayList;
import java.util.List;

class RaceControllerTest {
    private RaceController raceController;

    @BeforeEach
    void setUp() {
        raceController = new RaceController();
    }

    // 1. 입력값 검증 테스트
    @ParameterizedTest
    @ValueSource(strings = {
            "pobi,snghynchae", //이름이 5자를 초과한 경우
            "pobi,woni,",   // 이름 입력 시 쉼표로 끝난 경우
            ",pobi,woni",   // 이름 입력 시 쉼표로 시작한 경우
            "pobi,,woni",   // 이름을 입력하지 않은 경우
            "pobi",         // 차량을 1대만 입력한 경우
    })
    @DisplayName("자동차 이름 입력이 유효하지 않은 형식이면 예외를 던진다")
    void race_Fail_InvalidCarNames(String invalidInput) {

        String tryCountInput = "5";

        assertThatThrownBy(() -> raceController.race(invalidInput, tryCountInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "1.5", " ", "!", "-1", "0"})
    @DisplayName("시도 횟수가 유효하지 않은 숫자(문자, 0 이하 등)면 예외를 던진다")
    void race_Fail_InvalidTryCount(String invalidInput) {

        String carNamesInput = "pobi,woni";

        assertThatThrownBy(() -> raceController.race(carNamesInput, invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 2. 핵심 로직 테스트
    @Test
    @DisplayName("랜덤 값이 4, 3 -> pobi만 1칸 전진 -> pobi 단독 우승")
    void race_Success_SingleWinner() {
        String carNamesInput = "pobi,woni";
        String tryCountInput = "1";

        assertRandomNumberInRangeTest(
            () -> {
                String winner = raceController.race(carNamesInput, tryCountInput);
                assertThat(winner).isEqualTo("pobi");
            },
            4, 3
        );
    }

    @Test
    @DisplayName("첫번째에 pobi의 랜덤값이 4, woni의 랜덤값이 3, 두번째에서 pobi의 랜덤값이 5, woni의 랜덤값이 2 -> 각자 1칸씩 전진 -> 공동 우승")
    void race_Success_JointWinners() {
        String carNamesInput = "pobi,woni";
        String tryCountInput = "2";

        assertRandomNumberInRangeTest(
            () -> {
                String winner = raceController.race(carNamesInput, tryCountInput);
                assertThat(winner).isEqualTo("pobi,woni");
            },
            4, 5,
            3, 2
        );
    }

    // 3. 개별 메서드 테스트
    @Test
    @DisplayName("moveCar()는 랜덤 값이 4 이상이면 '-'를 추가한다")
    void moveCar_Moves() {
        List<String> progress = new ArrayList<>();

        assertRandomNumberInRangeTest(() -> raceController.moveCar(progress), 4);
        assertThat(progress).hasSize(1).contains("-");
    }

    @Test
    @DisplayName("moveCar()는 랜덤 값이 3 이하이면 아무것도 추가하지 않는다")
    void moveCar_Stops() {
        List<String> progress = new ArrayList<>();

        assertRandomNumberInRangeTest(() -> raceController.moveCar(progress), 3);
        assertThat(progress).isEmpty();
    }
}
