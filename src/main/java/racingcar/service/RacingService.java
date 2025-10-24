package racingcar.service;

import racingcar.controller.Message;
import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class RacingService {

    public RacingService(){}
    public String getGameHistory(List<String> carNameList,Integer tryNumber){
        String gameHistory = "";
        // 등록
        List<Car> cars = new ArrayList<>();
        for (String carName : carNameList){
            cars.add(Car.buildCar(carName));
        }

        // 게임
        for (int i = 1; i <= tryNumber; i++){
            for (Car car : cars){
                int randomNumber = Randoms.pickNumberInRange(0,9);
                car.updatePosition(randomNumber);
                String positionDrawing = "-".repeat(car.getCarPosition());
                String nowPostition = String.format(Message.PRINT_CAR_RECORD, car.getCarName(),positionDrawing);
                gameHistory = gameHistory + "\n"+nowPostition;
            }
            gameHistory = gameHistory + "\n";
        }

        // 게임 우승자 정하기
        List<String> winnerList = getWinners(cars);
        String winners = String.format(Message.PRINT_FINAL_WINNER, String.join(", ", winnerList));
        gameHistory += winners;
        return gameHistory;
    }

    public List<String> getWinners(List<Car> cars){
        List<String> winners = new ArrayList<>();
        Integer winnerPosition = 0;
        for (Car car : cars){
            Integer position = car.getCarPosition();
            if (position > winnerPosition){
                winnerPosition = position;
                winners = new ArrayList<>();
            }
            if (position == winnerPosition){
                winners.add(car.getCarName());
            }
        }
        return winners;
    }
}

