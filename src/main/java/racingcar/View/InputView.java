package racingcar.View;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class InputView {

    private String nameOfCars;
    private String numberOfTrials;

    public void getInput(){

        System.out.println("경주할 자동차 이름을 입력하세요. (이름은 쉼표(,) 기준으로 구분)");
        this.nameOfCars = Console.readLine();
        if (nameOfCars.contains(" ")){
            throw new IllegalArgumentException("입력값에 공백이 포함되어 있습니다.");
        } else if (nameOfCars.length() > 5){
            throw new IllegalArgumentException("이름이 5자 초과되었습니다.");
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        this.numberOfTrials = Console.readLine();

    }

    public List<String> getNameOfCars(){
        return stringToList(this.nameOfCars);
    }

    public int getNumberOfTrials(){
        return stringToInt(this.numberOfTrials);
    }

    private List<String> stringToList(String input){
        String[] nameArray = input.split(",");
        return Arrays.asList(nameArray);
    }

    private int stringToInt(String input){
        return Integer.parseInt(input);
    }

}
