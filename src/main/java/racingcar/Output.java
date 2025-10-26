package racingcar;

import java.sql.SQLOutput;
import java.util.List;

public class Output {

    public static void printRoundResult(List<Pair<String, Integer>> carsList) {
        for (int i = 0; i < carsList.size(); i++) {
            System.out.print(carsList.get(i).first + " : ");
            printCarLocation(carsList.get(i).second);
        }
        System.out.println();
    }
    
    public static void printWinners(List<String> winners) {
        System.out.print("최종 우승자 : ");
        if (winners.size() == 1) {
            System.out.print(winners.get(0));
        } else {
            for (int i = 0; i < winners.size() - 1; i++) {
                System.out.print(winners.get(i) + ", ");
            }
            System.out.print(winners.get(winners.size() - 1));
        }

    }

    public static void printCarLocation(Integer n) {
        for (int i = 0; i < n; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
