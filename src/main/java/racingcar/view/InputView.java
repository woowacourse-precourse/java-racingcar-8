package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    // todo 공백이 있는 경우 어떻게 할 것인가? 내부적인 처리?
    // todo 또한 구분자 , 뒤에 공백이 오면 어떻게 처리할 것인가?
    // todo 이름 중복 검증을 해야한다.
    public static String getCarNames(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        return Console.readLine();
    }

    // todo 공백이 있으면 내부적으로 trim으로 처리할 것인가?
    public static String getRounds(){
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }
}
