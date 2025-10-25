package racingcar;

import camp.nextstep.edu.missionutils.*;

import java.util.Arrays;


public class Application {

    static int check(int a){
        if (a >= 4) return 1;
        return 0;
    }

    static void update(int[] a, int index, int chk){
        if (chk == 1) a[index]++;
    }

    static void printTempRes(String[] name, int[] runNum, int index){
        System.out.println(name[index] + " : " + "-".repeat(runNum[index]));
    }

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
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
        System.out.println("시도할 횟수는 몇 회인가요?");
        String n = Console.readLine();
        int num;
        try{
            num = Integer.parseInt(n);
            if (num <= 0)  {
                throw new IllegalArgumentException("입력값은 양의 정수여야 합니다.");
            }
        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException("입력값은 양의 정수여야 합니다.");
        }

        System.out.println("\n실행 결과");

        int[] runNum = new int[name.length];

        for (int i = 0; i < num; i++){
            for (int j = 0 ; j < name.length; j++){
                int randomNum = Randoms.pickNumberInRange(0, 9);
                int chk = check(randomNum);
                update(runNum, j, chk);
                printTempRes(name, runNum, j);
            }
            System.out.println();
        }

    }
}
