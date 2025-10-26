package service;

import domain.RacingCar;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarServiceTest {

    private final InputStream standardIn = System.in;
    CarService carService = new CarService();

    @AfterEach
    void restoreSystemInput() {
        System.setIn(standardIn);
    }

    @DisplayName("경주할 자동차에 이름을 부여해서 생성하기")
    @Test
    void createCarList() {
        // Given
        RacingCar c1 = new RacingCar("c1");
        RacingCar c2 = new RacingCar("c2");
        RacingCar c3 = new RacingCar("c3");

        String input = "c1, c2, c3" + System.lineSeparator();;
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        // When
        List<RacingCar> carList = carService.createCarList();

        // Then
        Assertions.assertThat(carList).size().isEqualTo(3);
        Assertions.assertThat(carList).contains(c1, c2, c3);
    }

    @DisplayName("레이싱 우승자 구하기")
    @Test
    void getWinners() {
        // Given
        List<RacingCar> cars = new ArrayList<>();
        cars.add(new RacingCar("c1"));
        cars.add(new RacingCar("c2"));
        cars.add(new RacingCar("c3"));

        // When
        // Then
        Assertions.assertThat(carService.getWinners(cars)).size().isEqualTo(3);
        Assertions.assertThat(carService.getWinners(cars)).contains("c1", "c2", "c3");
    }

    @DisplayName("게임 라운드 입력 시 숫자가 아닌 값이 입력되는 경우")
    @Test
    void getInvalidGameRound() {
        // Given
        String input1 = "9";
        String input2 = "-19";
        String input3 = "input";
        String input4 = "9 9";

        // When
        // Then
        Assertions.assertThat(carService.getGameRound(input1)).isEqualTo(Integer.parseInt(input1));
        Assertions.assertThatThrownBy(() -> carService.getGameRound(input2))
                .isInstanceOf(IllegalArgumentException.class);
        Assertions.assertThatThrownBy(() -> carService.getGameRound(input3))
                .isInstanceOf(IllegalArgumentException.class);
        Assertions.assertThatThrownBy(() -> carService.getGameRound(input4))
                .isInstanceOf(IllegalArgumentException.class);
    }
}