package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String names =  sc1.nextLine();
        List<String> carNameList = parseInput(names);

        Scanner sc2 = new Scanner(System.in);
        System.out.println("시도할 횟수는 몇 회인가요?");
        int iterationCount = Integer.parseInt(sc2.nextLine());

        racingGame.start(carNameList,iterationCount);
    }

    //입력값을 ,로 나누는 메서드
    private static List<String> parseInput(String input){
            return Arrays.stream(input.split(","))
                    .collect(Collectors.toList());
    }
}
