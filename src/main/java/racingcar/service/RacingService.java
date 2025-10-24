package racingcar.service;

import racingcar.controller.Message;
import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class RacingService {

    public RacingService(){}
    public String getGameHistory(List<String> carNameList,Integer tryNumber){
        String gameHistory="";
        // 등록
        List<Car> cars=new ArrayList<>();
        for (String carName:carNameList){
            cars.add(Car.buildCar(carName));
        }

        // 게임
        for (int i=1;i<=tryNumber;i++){
            for (Car car:cars){
                int randomNumber=Randoms.pickNumberInRange(0,9);
                car.updatePosition(randomNumber);
                String positionDrawing="-".repeat(car.getCarPosition());
                String nowPostition=String.format(Message.PRINT_CAR_RECORD,car.getCarName(),positionDrawing);
                gameHistory=gameHistory+"\n"+nowPostition;
            }
            gameHistory=gameHistory+"\n";
        }

        // TODO : 우승자 구하기
        return gameHistory;
    }

    public String getWinners(){
        String winners="pobi";
        return winners;
    }
}

