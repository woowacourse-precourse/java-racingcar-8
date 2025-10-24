package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.car.Car;
import racingcar.car.CarFactory;
import racingcar.car.CarRacing;

import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputValue = Console.readLine();

        List<String> carNames = Spliter.splitDot(inputValue);
        Validator.lengthMoreThanFive(carNames);
        List<Car> carList = CarFactory.generateCarList(carNames);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int n = Integer.parseInt(Console.readLine());

        CarRacing racing = CarRacing.of(carList);
        System.out.println("실행 결과");
        for(int i = 0; i < n; ++i) {
            racing.race();
            System.out.println();
        }
        List<Car> winner = racing.getWinners();
        String winnerNames = Merger.mergeDot(winner);
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
