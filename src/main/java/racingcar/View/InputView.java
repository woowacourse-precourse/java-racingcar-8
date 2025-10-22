package racingcar.View;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public List<String> getNameOfCars(){

        String input;

        System.out.println("경주할 자동차 이름을 입력하세요. (이름은 쉼표(,) 기준으로 구분)");
        input = Console.readLine();
        
        return stringToList(input);
        
    }

    public int getNumberOfExecution(){

        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();

        return stringToInt(input);

    }

    private List<String> stringToList(String input){
        
        String[] nameArray = input.split(",");

        return Arrays.asList(nameArray);
        
    }

    private int stringToInt(String input){

        return Integer.parseInt(input);

    }

}
