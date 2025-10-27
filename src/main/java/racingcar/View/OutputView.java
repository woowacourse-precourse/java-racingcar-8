package racingcar.View;

import racingcar.Domain.RacingCar;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    public static void outPutExecuteResultInfo(){
        System.out.println("\n실행 결과");
    }

    public static void outputEachGame(List<RacingCar> racingCarList){
        for(RacingCar racingCar: racingCarList){
            System.out.print(racingCar.getRacingCarName() + " : ");
            for(int i = 0 ; i < racingCar.getCarPosition() ; i++){
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void outputWinners(List<RacingCar> winnerList){
        String winners = winnerList.stream()
                        .map(RacingCar::getRacingCarName)
                                .collect(Collectors.joining(", "));
        System.out.print("최종 우승자 : " + winners);
    }
}
