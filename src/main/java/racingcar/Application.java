package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        final CarFactory carFactory = new CarFactory();
        final CarUtils carUtils = new CarUtils();

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String str = Console.readLine();

        List<Car> cars = carFactory.makeCarList(str);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int round = StringUtils.convertStringToInteger(Console.readLine());

        carUtils.printRace(round, cars);

        carUtils.printWinner(cars);

    }
}
