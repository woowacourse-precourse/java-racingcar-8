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
        for (Car car : cars) {
            String positionBar = "-".repeat(car.getPosition());
            System.out.println(car.getName() + " : " + positionBar);
        }
        System.out.println(); // 라운드 간 공백
    }

    public static void race(List<Car> cars){
        for(Car car : cars){
            if(canMove(generateRandomNum())){
                car.move();
            }
        }
        printPosition(cars);
    }

    public static List<Car> findWinners(List<Car> cars){
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }
}
