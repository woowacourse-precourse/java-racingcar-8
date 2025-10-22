package racingcar;

import java.sql.SQLOutput;
import java.util.List;

public class Output {

    public static void printRoundResult(List<Pair<String, Integer>> carsList) {
        for(int i = 0; i < carsList.size(); i++) {
            System.out.print(carsList.get(i).first + " : ");
            for(int j=0; j<carsList.get(i).second; j++){
                System.out.print("-");
            }
            System.out.println();
        }
    }

    public static void printWinners(String[] winners) {
        System.out.print("최종 우승자 : ");
        if (winners.length == 1) {
            System.out.print(winners[0]);
        }
        else {
            for (int i = 0; i<winners.length - 1; i++) {
                System.out.print(winners[i] + ", ");
            }
            System.out.print(winners[winners.length-1]);
        }

    }
}
