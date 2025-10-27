package racingcar.View;

import racingcar.Domain.RacingCar;

import java.util.List;

public class OutputView {
    public static void outputEachGame(List<RacingCar> racingCarList){
        System.out.println("실행 결과\n");
        for(RacingCar racingCar: racingCarList){
            System.out.print(racingCar.getRacingCarName() + " : ");
            for(int i = 0 ; i < racingCar.getCarPosition() ; i++){
                System.out.print("-");
            }
            System.out.println();
        }
    }
}
