package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String[] cars = Console.readLine().split(",");

        checkCarNameIsValid(cars);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int attempt = Integer.parseInt(Console.readLine());

        int[] positions = new int[cars.length];

        runRace(cars, positions, attempt);
        printWinners(cars, positions);
    }

    private static void runRace(String[] cars, int[] positions, int attempt) {
        System.out.println("실행 결과");
        for (int i = 0; i < attempt; i++) {
            moveCars(cars, positions);
            System.out.println();
        }
    }

    private static void moveCars(String[] cars, int[] positions) {
        for (int j = 0; j < cars.length; j++) {
            attemptMove(j, positions);
            printCarMovement(cars[j], positions[j]);
        }
    }

    private static void attemptMove(int index, int[] positions) {
        int rand = Randoms.pickNumberInRange(0, 9);
        if (rand >= 4) {
            positions[index]++;
        }
    }

    private static void printCarMovement(String car, int position) {
        System.out.print(car + " : ");
        for (int k = 0; k < position; k++) {
            System.out.print("-");
        }
        System.out.println();
    }

    private static void printWinners(String[] cars, int[] positions) {
        int max = findMax(positions);

        System.out.print("최종 우승자 : ");
        boolean onlyOneCar = true;

        for (int i = 0; i < positions.length; i++) {
            if (positions[i] == max) {
                if (!onlyOneCar) {
                    System.out.print(", ");
                }
                System.out.print(cars[i]);
                onlyOneCar = false;
            }
        }
    }

    private static int findMax(int[] positions) {
        int max = 0;

        for (int position : positions) {
            if (position > max) {
                max = position;
            }
        }

        return max;
    }

    private static void checkCarNameIsValid(String[] cars) {
        for (String car : cars) {
            if(car.length() > 5) {
                throw new IllegalArgumentException();
            }
        }
    }
}
