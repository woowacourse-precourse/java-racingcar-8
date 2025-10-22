package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.sql.SQLOutput;

public class Input {

    public static String inputCars() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String cars = Console.readLine();
        return cars;
    }

    public static int inputTimes() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        int n = Integer.parseInt(Console.readLine());
        return n;
    }
}
