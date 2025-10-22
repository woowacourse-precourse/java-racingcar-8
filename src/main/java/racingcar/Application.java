package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carsInput = Console.readLine();
        String[] cars = carsInput.split(",");

        System.out.println("시도할 횟수는 몇 회인가요?");
        int reps = Integer.parseInt(Console.readLine());

        System.out.println("실행 결과");
        for (int i = 0; i < reps; i++) {
            for (String car : cars) {
                System.out.println(car + " : ");
            }
            System.out.println();
        }

        System.out.println("최종 우승자 : ");
    }
}
