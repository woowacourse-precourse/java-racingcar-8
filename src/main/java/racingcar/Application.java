package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.movestrategy.MoveStrategy;
import racingcar.movestrategy.RandomSixtyPercentMoveStrategy;
import racingcar.racingcar.RacingCar;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        String[] names = input.split(",");

        List<RacingCar> racingCars = new ArrayList<>();
        MoveStrategy moveStrategy = new RandomSixtyPercentMoveStrategy();

        for (String name : names) {
            racingCars.add(new RacingCar(name,moveStrategy));
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        int raceCnt = Integer.parseInt(Console.readLine());

        for(int i=0;i<raceCnt;i++){
            for (RacingCar racingCar : racingCars) {
                racingCar.move();
                racingCar.printMoveCnt();
            }
            System.out.println();
        }
    }

}
