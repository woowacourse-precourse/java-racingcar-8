package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    static String[] cars;

    public static void main(String[] args) {
        cars = getCars();
        int roundCount = getRoundCount();
        game(roundCount);
    }

    static String[] getCars () {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine().split(",");
    }

    static int getRoundCount () {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Integer.parseInt(Console.readLine());
    }

    static void game(int roundCount) {
        int[] positions = new int[cars.length];

        for (int i = 0; i < roundCount; i++) {
            for (int j = 0; j < cars.length; j++) {
                positions[j] += move();
            }
        }
    }

    static int move() {
        if (Randoms.pickNumberInRange(0, 9) >= 4) {
            return 1;
        } else {
            return 0;
        }
    }

}
