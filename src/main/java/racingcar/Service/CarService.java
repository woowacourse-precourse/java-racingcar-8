package racingcar.Service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.Domain.RacingCar;

import java.util.ArrayList;
import java.util.List;

public class CarService {

    private final List<RacingCar> racingCarList = new ArrayList<>();

    public List<RacingCar> getRacingCarList() {
        return racingCarList;
    }

    public int getRandomNumber(){
        return Randoms.pickNumberInRange(0, 9);
    }

    public void moveCarPosition(int randomNumber, RacingCar racingCar){
        if(randomNumber >= 4)
            racingCar.increaseCarPosition();
    }

    public String[] parseCarNames(String racingCarNames){
        return racingCarNames.split(",");
    }

    public RacingCar createRacingCar(String racingCarName){
        return new RacingCar(racingCarName);
    }

    public void createRacingCars(String racingCarInput){
        String[] racingCarNames = parseCarNames(racingCarInput);
        for(String racingCarName : racingCarNames){
            racingCarList.add(createRacingCar(racingCarName));
        }
    }

    public void doRace(List<RacingCar> racingCarList, int gameNumbers){
        while(gameNumbers-- > 0){
            for(RacingCar racingCar: racingCarList){
                moveCarPosition(getRandomNumber(), racingCar);
            }
        }
    }

    public List<RacingCar> getWinner(List<RacingCar> racingCarList){
        int maxCarPosition = racingCarList.stream()
                .mapToInt(RacingCar::getCarPosition)
                .max()
                .orElseThrow();

        return racingCarList.stream()
                .filter(racingCar -> racingCar.getCarPosition() == maxCarPosition)
                .toList();
    }
}