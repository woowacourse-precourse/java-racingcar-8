package racingcar.controller;

import java.util.Arrays;
import java.util.List;

import camp.nextstep.edu.missionutils.Console;

import racingcar.repository.RacingInfo;

import static racingcar.service.InputCarNamesVerification.inputCarsNameAllVerification;
import static racingcar.service.InputTimesVerification.inputTimesAllVerification;

public class InputVariable {

    public static void inputCarsName(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        List<String> inputList = listConversion(input);
        inputCarsNameAllVerification(inputList);
        RacingInfo racingInfo = RacingInfo.getInstance();
        racingInfo.saveCarNames(inputList);
    }

    public static void inputTimes(){
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        inputTimesAllVerification(input);
        RacingInfo racingInfo = RacingInfo.getInstance();
        int number = Integer.parseInt(input);
        racingInfo.saveTimes(number);
    }

    private static List<String> listConversion(String input){
        String[] racingName = input.split(",");
        return Arrays.asList(racingName);
    }
}
