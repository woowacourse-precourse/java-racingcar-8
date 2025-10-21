package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Application app=new Application();

        String[] names=app.input_name().split(",");
        int number=app.input_number();
        System.out.println(java.util.Arrays.toString(names));
        System.out.println(number);

    }
    public String input_name(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String name=Console.readLine();
        return name;
    }
    public int input_number() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        int number = Integer.parseInt(Console.readLine());
        return number;
    }

}
