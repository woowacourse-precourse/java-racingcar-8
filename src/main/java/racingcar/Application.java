package racingcar;

import camp.nextstep.edu.missionutils.Console;
import domain.Car.Car;
import method.MakeWinner;
import method.PrintExcutionOrder;
import method.PrintWinner;
import method.RandomCarAdvance;

import java.util.ArrayList;
import java.util.List;

public class Application {
  public static void main(String[] args) {

    List<Car> carList = new ArrayList<>();
    System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
    String carNames = Console.readLine();
    String[] carNameList = carNames.split(",");
    for(String name : carNameList) {
      carList.add(new Car(name));
    }

    System.out.println("시도할 횟수는 몇 회인가요?");
    String tryCountString = Console.readLine();
    int tryCount = tryCountString.charAt(0)-'0';

    System.out.println("실행 결과");
    RandomCarAdvance randomCarAdvance = new RandomCarAdvance(carList);
    PrintExcutionOrder printExcutionOrder = new PrintExcutionOrder();
    for(int i = 0; i < tryCount; i++) {
      randomCarAdvance.randomAdvance();
      printExcutionOrder.printNowExcution(carList);
    }

    MakeWinner makeWinner = new MakeWinner();
    makeWinner.MakeWinnerList(carList);
    PrintWinner printWinner = new PrintWinner(makeWinner);
    printWinner.PrintWinnerList();
  }
}
