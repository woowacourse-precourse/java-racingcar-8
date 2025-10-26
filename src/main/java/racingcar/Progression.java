package racingcar;

public class Progression {
    public static int[][] progress(int nAttempts, int nCars) {

        int[][] stepRecord = new int[nAttempts][nCars];
        int[][] stepSum = new int[nAttempts][nCars];


        for (int j = 0; j < nCars; j++) {
            stepRecord[0][j] = Racing.step();
            stepSum[0][j] = stepRecord[0][j];
        }

        for (int i = 1; i < nAttempts; i++){
            for (int j = 0; j < nCars; j++){
                stepRecord[i][j] = Racing.step();
                stepSum[i][j] = stepSum[i-1][j]+stepRecord[i][j];
            }
        }
        return stepSum;
    }
}
