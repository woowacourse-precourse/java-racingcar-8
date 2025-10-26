package service;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import constant.NumberConstant;
import constant.StringConstant;
import domain.RacingCar;
import java.util.Arrays;
import java.util.List;
import validation.CarValidation;
import validation.GameValidation;

public class CarService {

    private final CarValidation carValidation = new CarValidation();
    private final GameValidation gameValidation = new GameValidation();

    public List<RacingCar> createCarList() {
        List<String> names = getCarNames();
        return names.stream()
                .filter(carValidation::isValidName)
                .map(name -> new RacingCar(name.trim()))
                .toList();
    }

    private List<String> getCarNames() {
        String inputString = Console.readLine();
        return Arrays.asList(inputString.split(StringConstant.Delimiter));
    }

    public void moveCars(List<RacingCar> cars) {
        for  (RacingCar car : cars) {
            car.moveForward(tryMove());
        }
    }

    private int tryMove() {
        int randInt = Randoms.pickNumberInRange(0,9);
        if (randInt >= NumberConstant.MOVE_WEIGHT) {
            return 1;
        }
        return 0;
    }

    public List<String> getWinners(List<RacingCar> cars) {
        int maxDistance = getMaxDistance(cars);
        return cars.stream()
                .filter(car -> car.getForwardDistance() == maxDistance)
                .map(RacingCar::getName)
                .toList();
    }

    private int getMaxDistance(List<RacingCar> cars) {
        return cars.stream()
                .mapToInt(RacingCar::getForwardDistance)
                .max()
                .orElse(0);
    }

    public int getGameRound(String inputString) {
        gameValidation.isPossibleRound(inputString);
        return Integer.parseInt(inputString);
    }
}
