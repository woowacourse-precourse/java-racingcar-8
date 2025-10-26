package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("기본 기능 테스트 - 자동차 경주 실행")
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    @DisplayName("예외 테스트 - 5자를 초과하는 이름 입력")
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 테스트 - 공백이 포함된 입력")
    void 공백_포함_예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi, woni", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("단일 라운드 실행 - HashMap에 값이 증가하는지 확인")
    void runSingleRound_값증가_테스트() {
        // given
        HashMap<String, Integer> cars = new HashMap<>();
        cars.put("pobi", 0);
        cars.put("woni", 0);
        
        int initialPobi = cars.get("pobi");
        int initialWoni = cars.get("woni");
        
        // when
        Application.runSingleRound(cars);
        
        // then
        // 랜덤이므로 값이 증가했거나 그대로이거나
        assertThat(cars.get("pobi")).isGreaterThanOrEqualTo(initialPobi);
        assertThat(cars.get("woni")).isGreaterThanOrEqualTo(initialWoni);
    }

    @Test
    @DisplayName("우승자 선정 - 단독 우승자")
    void printCampions_단독우승자_테스트() {
        // given
        HashMap<String, Integer> cars = new HashMap<>();
        cars.put("pobi", 5);
        cars.put("woni", 3);
        cars.put("jun", 2);
        Queue<String> winners = new LinkedList<>();
        
        // when
        Application.printCampions(cars, winners);
        
        // then
        assertThat(winners).hasSize(1);
        assertThat(winners).contains("pobi");
    }

    @Test
    @DisplayName("우승자 선정 - 공동 우승자")
    void printCampions_공동우승자_테스트() {
        // given
        HashMap<String, Integer> cars = new HashMap<>();
        cars.put("pobi", 5);
        cars.put("woni", 5);
        cars.put("jun", 3);
        Queue<String> winners = new LinkedList<>();
        
        // when
        Application.printCampions(cars, winners);
        
        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    @DisplayName("우승자 선정 - 모든 자동차가 0점")
    void printCampions_모두0점_테스트() {
        // given
        HashMap<String, Integer> cars = new HashMap<>();
        cars.put("pobi", 0);
        cars.put("woni", 0);
        Queue<String> winners = new LinkedList<>();
        
        // when
        Application.printCampions(cars, winners);
        
        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    @DisplayName("여러 라운드 실행 후 결과 출력 확인")
    void 여러_라운드_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni,jun", "5");
                assertThat(output()).contains("최종 우승자 : ");
            },
            MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD,
            STOP, STOP, STOP,
            MOVING_FORWARD, MOVING_FORWARD, STOP,
            MOVING_FORWARD, STOP, STOP,
            MOVING_FORWARD, STOP, STOP
        );
    }

    @ParameterizedTest
    @DisplayName("파라미터 테스트 - 다양한 자동차 이름 조합")
    @ValueSource(strings = {"pobi,woni", "a,b,c", "east,west,south,north"})
    void 다양한_자동차_이름_테스트(String carNames) {
        assertRandomNumberInRangeTest(
            () -> {
                run(carNames, "1");
                assertThat(output()).contains("최종 우승자 : ");
            },
            MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD, MOVING_FORWARD
        );
    }

    @Test
    @DisplayName("파라미터 테스트 - 시도 횟수 3회")
    void 시도_횟수_3회_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "3");
                assertThat(output()).contains("최종 우승자 : ");
            },
            MOVING_FORWARD, STOP, MOVING_FORWARD, STOP, MOVING_FORWARD, STOP
        );
    }

    @Test
    @DisplayName("통합 테스트 - 전체 프로세스 검증")
    void 전체_프로세스_통합_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,crong,honux", "3");
                String output = output();
                
                // 결과 출력 형식 검증
                assertThat(output).contains("pobi :");
                assertThat(output).contains("crong :");
                assertThat(output).contains("honux :");
                assertThat(output).contains("최종 우승자 :");
                
                // 하이픈(-) 출력 확인
                assertThat(output).contains("-");
            },
            MOVING_FORWARD, MOVING_FORWARD, STOP,
            MOVING_FORWARD, STOP, STOP,
            MOVING_FORWARD, STOP, STOP
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
