package racingcar.domain;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class WinnerDeciderTest {
    @Mock
    private Car car1;

    @Mock
    private Car car2;

    @Mock
    private Car car3;

    @Mock
    private Car car4;

    private WinnerDecider winnerDecider;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        winnerDecider = new WinnerDecider();
    }

    @Test
    @DisplayName("단독 우승자가 있는 경우")
    void getWinners_ReturnsSingleWinner_WhenOneCarIsAhead() {
        // given
        when(car1.getName()).thenReturn("car1");
        when(car2.getName()).thenReturn("car2");
        when(car3.getName()).thenReturn("car3");

        when(car1.getPosition()).thenReturn(5);
        when(car2.getPosition()).thenReturn(3);
        when(car3.getPosition()).thenReturn(2);

        List<Car> cars = List.of(car1, car2, car3);

        // when
        List<String> winners = winnerDecider.getWinners(cars);

        // then
        assertThat(winners).hasSize(1);
        assertThat(winners).containsExactly("car1");
    }

    @Test
    @DisplayName("공동 우승자가 2명인 경우")
    void getWinners_ReturnsMultipleWinners_WhenTwoCarsAreTied() {
        // given
        when(car1.getName()).thenReturn("car1");
        when(car2.getName()).thenReturn("car2");
        when(car3.getName()).thenReturn("car3");

        when(car1.getPosition()).thenReturn(5);
        when(car2.getPosition()).thenReturn(5);
        when(car3.getPosition()).thenReturn(3);

        List<Car> cars = List.of(car1, car2, car3);

        // when
        List<String> winners = winnerDecider.getWinners(cars);

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("car1", "car2");
    }

    @Test
    @DisplayName("모든 차가 공동 우승인 경우")
    void getWinners_ReturnsAllCars_WhenAllCarsAreTied() {
        // given
        when(car1.getName()).thenReturn("car1");
        when(car2.getName()).thenReturn("car2");
        when(car3.getName()).thenReturn("car3");

        when(car1.getPosition()).thenReturn(4);
        when(car2.getPosition()).thenReturn(4);
        when(car3.getPosition()).thenReturn(4);

        List<Car> cars = List.of(car1, car2, car3);

        // when
        List<String> winners = winnerDecider.getWinners(cars);

        // then
        assertThat(winners).hasSize(3);
        assertThat(winners).containsExactlyInAnyOrder("car1", "car2", "car3");
    }
}
