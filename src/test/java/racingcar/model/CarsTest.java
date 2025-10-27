package racingcar.model;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CarsTest {
    @Test
    void 정상적으로_우승자를_반환한다() {
        Car pobi = Car.fromName("pobi");
        Car woni = Car.fromName("woni");

        pobi.moveForward(() -> true);
        woni.moveForward(() -> false);

        Cars cars = new Cars(List.of(pobi, woni));

        List<CarInfo> winners = cars.getWinners();

        Assertions.assertEquals(1, winners.size());
        Assertions.assertEquals("pobi", winners.get(0).name());
    }

    @Test
    void 우승자가_여러명일_경우_정상적으로_우승자를_반환한다() {
        Car pobi = Car.fromName("pobi");
        Car jun = Car.fromName("jun");

        pobi.moveForward(() -> true);
        jun.moveForward(() -> true);

        Cars cars = new Cars(List.of(pobi, jun));

        List<CarInfo> winners = cars.getWinners();

        Assertions.assertEquals(2, winners.size());

        List<String> winnerNames = winners.stream()
                .map(CarInfo::name)
                .toList();

        Assertions.assertTrue(winnerNames.containsAll(List.of("pobi", "jun")));
    }
}
