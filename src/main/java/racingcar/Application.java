package racingcar;

import java.util.Scanner;
import java.util.Arrays;
import java.util.List;

public class Application {

    public static class Car {
        private final String name;
        private int position;

        public Car(String name) {
            this.name = name;
            this.position = 0;
        }
    }

    public static class CarNames {

        public static List<String> splitCarNames(String input) {

            return Arrays.asList(input.split(","));
        }
    }

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        int n = sc.nextInt();

        List<String> carnames = CarNames.splitCarNames(line);
        sc.close();
    }
}
