package racingcar;

import java.util.ArrayList;
import java.util.Arrays;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = readLine();
        String[] carNames = input.split(",");
        System.out.println(Arrays.toString(carNames));
        ArrayList<RacingCar> racingCars = makeCarList(carNames);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int tryCount = Integer.parseInt(readLine());

        printMoveCounts(racingCars);
    }

    public static ArrayList<RacingCar> makeCarList(String[] carNames) {
        ArrayList<RacingCar> racingCars = new ArrayList<>();
        for (String carName : carNames) {
            racingCars.add(new RacingCar(carName));
        }
        return racingCars;
    }

    public static void printMoveCounts(ArrayList<RacingCar> racingCars) {
        for (int i=0;i<racingCars.size();i++) {
            System.out.print(racingCars.get(i).carName + " : ");
            for (int j=0;j<racingCars.get(i).moveCount;j++) {
                System.out.println("-");
            }
            System.out.println();
        }
    }
}
