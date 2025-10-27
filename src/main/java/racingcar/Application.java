package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.net.SocketOption;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Application app = new Application();

        String[] names = app.inputName();
        int number = app.inputNumber();

        List<String> race = app.start(names);

    }


    public String[] inputName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String name = Console.readLine();

        String[] names=name.split(",");
        for(String n: names){
            validateCarName(n);
        }
        return names;
    }

    public int inputNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input=Console.readLine();
        return validateTryNumber(input);
    }

    public List<String> start(String[] name) {
        System.out.println("\n실행 결과\n");
        List<String> start = new ArrayList<>();
        for (String s : name) {
            start.add(s + " : ");
        }
        return start;
    }

    public void validateCarName(String name){
        name = name.trim();
        if(name.isEmpty()){
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if(name.length()>5){
            throw new IllegalArgumentException("자동차 이름은 5글자를 초과할 수 없습니다.");
        }
    }

    public int validateTryNumber(String input){
        try{
            int number = Integer.parseInt(input);
            if(number<=0){
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return number;
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력 가능합니다.");
        }
    }
}
