package racingcar.View;

import racingcar.Domain.RacingCar;

import javax.swing.plaf.LabelUI;
import java.util.List;
import java.util.stream.Collectors;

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

    public static void outputWinners(List<RacingCar> winnerList){
        String winners = winnerList.stream()
                        .map(RacingCar::getRacingCarName)
                                .collect(Collectors.joining(", "));
        System.out.print("최종우승자 : " + winners);
    }
}
