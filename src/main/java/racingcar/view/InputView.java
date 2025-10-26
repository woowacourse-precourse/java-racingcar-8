package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String scanInputName(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputName = Console.readLine();
        if(inputName == null || inputName.isBlank()){
            throw new IllegalArgumentException("자동차 이름을 잘못 입력하셨습니다.");
        }
        return inputName;
    }

    public int scanInputCount(){
        System.out.println("시도할 횟수는 몇 회인가요?");
        String inputCount = Console.readLine();
        int plusValue = Integer.parseInt(inputCount);
        System.out.println();

        if(inputCount == null || inputCount.isBlank()){
            throw new IllegalArgumentException("이동 횟수를 잘못 입력하셨습니다.");
        }
        if(plusValue < 0){
            throw new IllegalArgumentException("이동 횟수는 1 이상이어야 합니다.");
        }

        int Count = Integer.parseInt(inputCount);
        return Count;
    }


}
