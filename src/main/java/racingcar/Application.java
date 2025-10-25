package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        System.out.print("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String temp = Console.readLine();
        if (temp == null || temp.isEmpty()) {
            throw new IllegalArgumentException("입력값이 존재하지 않습니다.");
        }
        String name[] = temp.split(",");
        for (String s : name){
            if (s.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5글자 이하여야 합니다.");
            }
        }
        System.out.print("시도할 횟수는 몇 회인가요?");
        String n = Console.readLine();
        int num;
        try{
            num = Integer.parseInt(n);
            if (num < 0)  {
                throw new IllegalArgumentException("입력값은 양의 정수여야 합니다.");
            }
        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException("입력값은 양의 정수여야 합니다.");
        }
    }
}
