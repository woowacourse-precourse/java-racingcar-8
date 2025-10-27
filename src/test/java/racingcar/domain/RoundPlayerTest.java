package racingcar.domain;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import racingcar.util.MoveCondition;

class RoundPlayerTest {

    @Mock
    private MoveCondition moveCondition;

    @Mock
    private Car car1;

    @Mock
    private Car car2;

    private RoundPlayer roundPlayer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        roundPlayer = new RoundPlayer(moveCondition);
    }

    @Test
    @DisplayName("moveCondition이 true일 때 모든 자동차가 이동해야 한다")
    void play_whenCanMoveIsTrue_allCarsMove() {
        // given
        List<Car> cars = Arrays.asList(car1, car2);
        when(moveCondition.canMove()).thenReturn(true);

        // when
        roundPlayer.play(cars);

        // then
        verify(car1, times(1)).move();
        verify(car2, times(1)).move();
    }

    @Test
    @DisplayName("moveCondition이 false일 때 자동차는 이동하지 않는다")
    void play_whenCanMoveIsFalse_carsDoNotMove() {
        // given
        List<Car> cars = Arrays.asList(car1, car2);
        when(moveCondition.canMove()).thenReturn(false);

        // when
        roundPlayer.play(cars);

        // then
        verify(car1, never()).move();
        verify(car2, never()).move();
    }

    @Test
    @DisplayName("일부 차만 이동 조건을 만족하면 해당 차만 이동한다")
    void play_SomeCarsMove_WhenConditionIsPartiallyTrue() {
        // given
        List<Car> cars = Arrays.asList(car1, car2);
        when(moveCondition.canMove())
                .thenReturn(true)   // car1 이동
                .thenReturn(false);  // car2 정지

        // when
        roundPlayer.play(cars);

        // then
        verify(car1, times(1)).move();
        verify(car2, never()).move();
    }
}
