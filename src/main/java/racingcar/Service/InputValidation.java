package racingcar.Service;

import racingcar.Domain.RacingCar;

import java.util.List;

public class InputValidation {
    public static void racingCarInputValidation(List<RacingCar> racingCarList) throws IllegalArgumentException{
        checkRacingCarNumbers(racingCarList);
        checkRackingCarNames(racingCarList);
    }

    public static void checkIsEmpty(String racingCarNames) {
        if (racingCarNames.isEmpty()) {
            throw new IllegalArgumentException("입력이 없습니다.");
        }
    }

    public static void checkGameNumbers(int gameNumbers){
        if(gameNumbers < 1){
            throw new IllegalArgumentException("게임 횟수는 1 이상이어야 합니다.");
        }
    }

    private static void checkRacingCarNumbers(List<RacingCar> racingCarList){
        if(racingCarList.size() <= 1){
            throw new IllegalArgumentException("자동차는 2대 이상이어야 합니다.");
        }
    }

    private static void checkRackingCarNames(List<RacingCar> racingCarList){
        for(RacingCar racingCar: racingCarList){
            if(racingCar.getRacingCarName().length() > 5){
                throw new IllegalArgumentException("차량의 이름은 5자 이하여야 합니다.");
            }
        }
    }
}
