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

        //carName blank거나 null이면 예외 발생
        if(names.isEmpty() || names.isBlank()){
            throw new IllegalArgumentException();
        }

        List<String> carNameList = parseInput(names);

        Scanner sc2 = new Scanner(System.in);
        System.out.println("시도할 횟수는 몇 회인가요?");
        int iterationCount = Integer.parseInt(sc2.nextLine());

        //carName 5글자 초과시 예외 발생
        if(upperThanLimit(carNameList,5)) {
            throw new IllegalArgumentException();
        }
        racingGame.start(carNameList,iterationCount);
    }

    //입력값을 ,로 나누는 메서드
    private static List<String> parseInput(String input){
            return Arrays.stream(input.split(","))
                    .collect(Collectors.toList());
    }

    private static boolean upperThanLimit(List<String> stringList, int limit){
        boolean result = false;

        for(String str : stringList){
            if(str.length()>limit){
                result = true;
                break;
            }
        }
        return result;
    }
}
