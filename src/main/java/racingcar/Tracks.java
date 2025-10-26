package racingcar;

public class Tracks {
    private static int round;
    private static int[][] stepSum;
    private static int carNumber;

    public static void print(int round, int[][] stepSum, String[] carNames, int nCars) {

        for (int i=0 ; i < nCars ; i++) {
            System.out.print(carNames[i] + " : ");
            distance(round, stepSum,i);
            System.out.println("");
        }
    }

    public static void distance(int round, int[][] stepSum, int carNumber){
        Tracks.round = round;
        Tracks.stepSum = stepSum;
        Tracks.carNumber = carNumber;

        for (int i=0 ; i < stepSum[round][carNumber]; i++) {
            System.out.print("-");
        }
    }
}
