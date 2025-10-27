package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RacingGame {
    private static int generateRandomNum(){
        return Randoms.pickNumberInRange(0, 9);
    }
    private static boolean canMove(int randomNumber){
        return randomNumber >= 4;
    }

    private static void printPosition(List<Car> cars){

    }

    public static void race(List<Car> cars){
        for(Car car : cars){
            if(canMove(generateRandomNum())){
                car.move();
            }
        }
        printPosition(cars);
    }
}
