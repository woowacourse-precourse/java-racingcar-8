package racingcar;

import static java.util.Arrays.stream;
import java.util.OptionalInt;

public class Winners {
    public static String find(int nAttempts, int[][]stepSum, String[] carNames, int nCars){

        int[] results = new int [nCars];

        System.arraycopy(stepSum[nAttempts-1], 0, results, 0, nCars);


        OptionalInt winningDistance = stream(results).max();
        String winners = "";
        int nWinners = 1;


        for (int i = 0; i < nCars; i++){
            if (results[i] == winningDistance.getAsInt() && nWinners==1) {
                winners = winners + carNames[i];
                nWinners++;
            }
            else if (results[i] == winningDistance.getAsInt()) {
                winners = winners + ", " + carNames[i];
                nWinners++;

            }


        }

        return winners;
    }
}
