package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        String carInput = readLine();
        String[] carsName = carInput.split(",");
        int carsLength = carsName.length;

        Car[] cars = new Car[carsLength];
        for(int i=0;i< carsLength;i++){
            cars[i] = new Car(carsName[i]);
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        String attemptsInput = readLine();
        int attempts = Integer.parseInt(attemptsInput);
    }
}
