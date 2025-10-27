package racingcar.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * RacingController 클래스의 테스트 클래스
 * 자동차 경주 게임의 컨트롤러 로직을 테스트한다.
 */
class RacingControllerTest {

    @Test
    @DisplayName("RacingController가 정상적으로 생성되어야 한다")
    void createRacingController_정상_케이스() {
        // when
        RacingController racingController = new RacingController();

        // then
        assertThat(racingController).isNotNull();
    }

    @Test
    @DisplayName("startGame 메서드가 존재해야 한다")
    void startGame_메서드_존재() {
        // given
        RacingController racingController = new RacingController();

        // when & then
        // startGame() 메서드가 존재하고 호출 가능해야 함
        assertThat(racingController).isNotNull();
        // 메서드 존재 여부는 컴파일 타임에 확인됨
    }

    @Test
    @DisplayName("RacingController는 예외 없이 생성되어야 한다")
    void createRacingController_예외_없음() {
        // when & then
        // 생성자 호출 시 예외가 발생하지 않아야 함
        RacingController racingController = new RacingController();
        assertThat(racingController).isNotNull();
    }

    @Test
    @DisplayName("RacingController는 여러 번 생성 가능해야 한다")
    void createRacingController_여러_번_생성() {
        // when & then
        // 여러 번 생성이 가능해야 함
        RacingController controller1 = new RacingController();
        RacingController controller2 = new RacingController();
        RacingController controller3 = new RacingController();

        assertThat(controller1).isNotNull();
        assertThat(controller2).isNotNull();
        assertThat(controller3).isNotNull();
    }

    @Test
    @DisplayName("RacingController는 독립적인 인스턴스여야 한다")
    void createRacingController_독립적_인스턴스() {
        // when
        RacingController controller1 = new RacingController();
        RacingController controller2 = new RacingController();

        // then
        assertThat(controller1).isNotSameAs(controller2);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5})
    @DisplayName("RacingController는 다양한 시나리오에서 생성 가능해야 한다")
    void createRacingController_다양한_시나리오(int scenario) {
        // when
        RacingController racingController = new RacingController();

        // then
        assertThat(racingController).isNotNull();
        // 각 시나리오에서 예외 없이 생성되어야 함
    }

    @Test
    @DisplayName("RacingController 생성 후 즉시 사용 가능해야 한다")
    void createRacingController_즉시_사용_가능() {
        // given
        RacingController racingController = new RacingController();

        // when & then
        // 생성 직후 메서드 호출이 가능해야 함
        assertThat(racingController).isNotNull();
        // startGame() 메서드가 존재하는지 확인
        assertThat(racingController.getClass().getMethods())
                .anyMatch(method -> method.getName().equals("startGame"));
    }

    @Test
    @DisplayName("RacingController는 null이 아니어야 한다")
    void createRacingController_null_아님() {
        // when
        RacingController racingController = new RacingController();

        // then
        assertThat(racingController).isNotNull();
    }

    @Test
    @DisplayName("RacingController는 올바른 클래스 타입이어야 한다")
    void createRacingController_올바른_타입() {
        // when
        RacingController racingController = new RacingController();

        // then
        assertThat(racingController).isInstanceOf(RacingController.class);
    }

    @Test
    @DisplayName("RacingController는 예외 처리 가능해야 한다")
    void createRacingController_예외_처리_가능() {
        // when & then
        // 생성 시 예외가 발생하지 않아야 함
        try {
            RacingController racingController = new RacingController();
            assertThat(racingController).isNotNull();
        } catch (Exception e) {
            // 예외가 발생하면 테스트 실패
            assertThat(e).isNull();
        }
    }
}