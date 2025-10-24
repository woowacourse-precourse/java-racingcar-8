package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    static String[] cars;

    public static void main(String[] args) {
        cars = getCars();
    }

    static String[] getCars () {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine().split(",");
    }
}
