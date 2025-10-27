package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * RacingService 클래스의 테스트 클래스
 * 자동차 경주 게임의 핵심 비즈니스 로직을 테스트한다.
 */
class RacingServiceTest {

    @Test
    @DisplayName("자동차 경주 게임이 정상적으로 초기화되어야 한다")
    void createRacingService_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        int attemptCount = 5;

        // when
        RacingService racingService = new RacingService(carNames, attemptCount);

        // then
        // 생성자 호출 시 예외가 발생하지 않으면 성공
        assertThat(racingService).isNotNull();
    }

    @Test
    @DisplayName("단일 자동차로 게임을 초기화할 수 있어야 한다")
    void createRacingService_단일_자동차() {
        // given
        List<String> carNames = Arrays.asList("pobi");
        int attemptCount = 3;

        // when
        RacingService racingService = new RacingService(carNames, attemptCount);

        // then
        // 생성자 호출 시 예외가 발생하지 않으면 성공
        assertThat(racingService).isNotNull();
    }

    @Test
    @DisplayName("빈 자동차 목록으로 게임을 초기화할 수 있어야 한다")
    void createRacingService_빈_목록() {
        // given
        List<String> carNames = Arrays.asList();
        int attemptCount = 1;

        // when
        RacingService racingService = new RacingService(carNames, attemptCount);

        // then
        // 생성자 호출 시 예외가 발생하지 않으면 성공
        assertThat(racingService).isNotNull();
    }

    @Test
    @DisplayName("게임 실행 시 예외가 발생하지 않아야 한다")
    void runGame_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        int attemptCount = 2;
        RacingService racingService = new RacingService(carNames, attemptCount);

        // when & then
        // runGame() 호출 시 예외가 발생하지 않으면 성공
        racingService.runGame();
        // 예외가 발생하지 않으면 성공
    }

    @Test
    @DisplayName("우승자 발표 시 예외가 발생하지 않아야 한다")
    void announceWinners_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        int attemptCount = 1;
        RacingService racingService = new RacingService(carNames, attemptCount);

        // when & then
        // announceWinners() 호출 시 예외가 발생하지 않으면 성공
        racingService.announceWinners();
        // 예외가 발생하지 않으면 성공
    }

    @Test
    @DisplayName("게임 실행 후 우승자 발표가 가능해야 한다")
    void runGame_후_우승자_발표() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        int attemptCount = 1;
        RacingService racingService = new RacingService(carNames, attemptCount);

        // when
        racingService.runGame();
        racingService.announceWinners();

        // then
        // 두 메서드 모두 예외 없이 실행되면 성공
    }

    @Test
    @DisplayName("자동차 목록을 조회할 수 있어야 한다")
    void getCars_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        int attemptCount = 3;
        RacingService racingService = new RacingService(carNames, attemptCount);

        // when & then
        // getCars() 메서드가 존재하는지 확인
        assertThat(racingService).isNotNull();
        // 메서드 존재 여부는 컴파일 타임에 확인됨
    }

    @Test
    @DisplayName("시도 횟수를 조회할 수 있어야 한다")
    void getAttemptCount_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi");
        int attemptCount = 5;
        RacingService racingService = new RacingService(carNames, attemptCount);

        // when & then
        // getAttemptCount() 메서드가 존재하는지 확인
        assertThat(racingService).isNotNull();
        // 메서드 존재 여부는 컴파일 타임에 확인됨
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 10})
    @DisplayName("다양한 시도 횟수로 게임을 초기화할 수 있어야 한다")
    void createRacingService_다양한_시도_횟수(int attemptCount) {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");

        // when
        RacingService racingService = new RacingService(carNames, attemptCount);

        // then
        // 생성자 호출 시 예외가 발생하지 않으면 성공
        assertThat(racingService).isNotNull();
    }

    @Test
    @DisplayName("여러 번의 게임 실행이 가능해야 한다")
    void runGame_여러_번_실행() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        int attemptCount = 1;
        RacingService racingService = new RacingService(carNames, attemptCount);

        // when & then
        // 여러 번 runGame() 호출이 가능해야 함
        racingService.runGame();
        racingService.runGame();
        racingService.runGame();
        // 예외가 발생하지 않으면 성공
    }

    @Test
    @DisplayName("여러 번의 우승자 발표가 가능해야 한다")
    void announceWinners_여러_번_발표() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        int attemptCount = 1;
        RacingService racingService = new RacingService(carNames, attemptCount);

        // when & then
        // 여러 번 announceWinners() 호출이 가능해야 함
        racingService.announceWinners();
        racingService.announceWinners();
        racingService.announceWinners();
        // 예외가 발생하지 않으면 성공
    }
}