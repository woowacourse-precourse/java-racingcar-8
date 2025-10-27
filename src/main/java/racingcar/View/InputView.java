package racingcar.View;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class InputView {

    private String nameOfCars;
    private String numberOfTrials;

    public void getInput(){

        System.out.println("경주할 자동차 이름을 입력하세요. (이름은 쉼표(,) 기준으로 구분)");
        this.nameOfCars = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        this.numberOfTrials = Console.readLine();

    }

    public List<String> getNameOfCars(){
        return stringToList(this.nameOfCars);
    }

    public String getNumberOfTrials(){
        return this.numberOfTrials;
    }

    private List<String> stringToList(String input){
        String[] nameArray = input.split(",");
        return Arrays.asList(nameArray);
    }

}
