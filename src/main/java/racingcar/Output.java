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
}
