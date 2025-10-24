package racingcar.racinggame.helper;

import java.util.ArrayList;
import java.util.List;
import racingcar.racinggame.RacingCar;

public class TestRacingCarsFactory {

    public static List<RacingCar> createRacingCars(long... positions){
        Integer nameIndex = 0;
        ArrayList<RacingCar> result = new ArrayList<>(positions.length);
        for (long position : positions) {
            result.add(new RacingCar(nameIndex.toString(),position));
            nameIndex++;
        }
        return result;
    }
}
