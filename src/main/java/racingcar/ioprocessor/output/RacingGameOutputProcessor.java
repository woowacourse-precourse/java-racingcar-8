package racingcar.ioprocessor.output;

import racingcar.racingcar.RacingCar;

import java.util.List;

public class RacingGameOutputProcessor {

    public void printResultText(){
        System.out.println("실행 결과");
    }

    public void printMoveCnt(RacingCar racingCar) {
        System.out.print(racingCar.getName() + " : ");
        for (int i = 0; i < racingCar.getMoveCnt(); i++) {
            System.out.print('-');
        }
        System.out.println();
    }

    public void printWinners(List<String> winnerNames) {
        System.out.println("최종 우승자 : " + String.join(", ", winnerNames));
    }

    public void println(){
        System.out.println();
    }

}
