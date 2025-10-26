package racingcar;

public class Output {
    public static void results(String[] carNames, int nAttempts) {
        System.out.println("");
        System.out.println("실행 결과");
        int nCars = carNames.length;

        int[][] stepSum = Progression.progress(nAttempts, nCars);

        for (int i = 0; i < nAttempts; i++) {
            Tracks.print(i, stepSum, carNames, nCars);
            System.out.println("");
        }
        System.out.print("최종 우승자 : " + Winners.find(nAttempts,stepSum,carNames,nCars));
    }
}
