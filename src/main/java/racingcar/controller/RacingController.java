package racingcar.controller;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.model.Car;
import racingcar.view.RacingcarInput;
import racingcar.view.RacingcarOutput;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    public void run(){

        List<String> carNames = RacingcarInput.inputRacingcarName();
        int round = RacingcarInput.inputRacingRound();

        List<Car> carList = new ArrayList<>();
        for (String carName : carNames) {
            Car car = new Car(carName);
            carList.add(car);
        }

        System.out.println();

        System.out.println("실행 결과");
        for (int i = 0; i < round; i++) {
            Round(carList);
            RacingcarOutput.printCarsPosition(carList);
        }

        List<Car> winnerList = findWinners(carList);
        RacingcarOutput.printWinners(winnerList);
    }

    private void Round (List<Car> cars){
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0,9);
            if(randomNumber >= 4){
                car.move();
            }
            // 👇 디버깅용 출력
//            System.out.println(
//                    car.getName() + "의 랜덤값: " + randomNumber + " → 위치: " + car.getPosition()
//            );
        }
    }

    private List<Car> findWinners(List<Car> cars){
        List<Car> winnerList = new ArrayList<>();
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
                winnerList = new ArrayList<>();
                winnerList.add(car);
            }
            else if(car.getPosition() == maxPosition){
                winnerList.add(car);
            }

        }
        return winnerList;
    }
}
