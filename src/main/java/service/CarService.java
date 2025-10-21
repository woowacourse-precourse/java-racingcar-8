package service;

import camp.nextstep.edu.missionutils.Console;
import constant.StringConstant;
import domain.RacingCar;
import java.util.Arrays;
import java.util.List;

public class CarService {
    public List<RacingCar> createCarList() {
        List<String> names = getCarNames();
        return names.stream()
                .map(name -> new RacingCar(name.trim()))
                .toList();
    }

    private List<String> getCarNames() {
        String inputString = Console.readLine();
        return Arrays.asList(inputString.split(StringConstant.Delimiter));
    }
}
