package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

// ApplicationTest에서 사용된 NsTest를 상속해서 사용
class CarTest extends NsTest {

    private Car car;

    //각 테스트 실행 전 테스트용 Car 객체 생성
    @BeforeEach
    void setUp() {
        car = new Car("pobi");
    }

    @Test
    @DisplayName("랜덤값이 4 이상인 경우 전진")
    void move_forward() {
        // 파라미터1: 실행할 람다, 파라미터2: 사용할 랜덤값
        // 4, 9 랜덤값으로 position을 1, 2로 차례로 이동
        assertRandomNumberInRangeTest(
                () -> car.move(),
                4
        );
        assertThat(car.getPosition()).isEqualTo(1);

        assertRandomNumberInRangeTest(
                () -> car.move(),
                9
        );
        assertThat(car.getPosition()).isEqualTo(2);


    }

    @Test
    @DisplayName("랜덤값이 3 이하인 경우 정지")
    void stop_move() {
        // 3, 0 랜덤값으로 position 0에서 변경 없음
        assertRandomNumberInRangeTest(
                () -> car.move(),
                3
        );
        assertThat(car.getPosition()).isEqualTo(0);

        assertRandomNumberInRangeTest(
                () -> car.move(),
                0
        );
        assertThat(car.getPosition()).isEqualTo(0);

    }


    // Application.main 실행 불필요
    @Override
    protected void runMain() {}
}
