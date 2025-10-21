package service;

import domain.RacingCar;
import java.io.ByteArrayInputStream;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarServiceTest {

    CarService carService = new CarService();

    @DisplayName("경주할 자동차에 이름을 부여해서 생성하기")
    @Test
    void createCarList() {
        // Given
        RacingCar c1 = new RacingCar("c1");
        RacingCar c2 = new RacingCar("c2");
        RacingCar c3 = new RacingCar("c3");

        String input = "c1, c2, c3";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        // When
        List<RacingCar> carList = carService.createCarList();

        // Then
        Assertions.assertThat(carList).size().isEqualTo(3);
        Assertions.assertThat(carList).contains(c1, c2, c3);
    }
}