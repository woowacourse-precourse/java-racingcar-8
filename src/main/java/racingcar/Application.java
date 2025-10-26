package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Racing{
    private String[] namesArr;
    private int times;
    private Integer[] forwardArr;

    Racing(String[] namesArr, int times){
        this.namesArr = namesArr;
        this.times = times;
        this.forwardArr = new Integer[namesArr.length];
        Arrays.fill(forwardArr,0);
    }

    public void gameResult(){
        System.out.println("\n실행 결과");
        for(int i=0; i<times; i++){
            for(int j = 0; j < namesArr.length; j++){
                if(goOrStop()) forwardArr[j]++;
                System.out.println(namesArr[j] + " : " + "-".repeat(forwardArr[j]));
            }
            System.out.println();
        }
        printResult();
    }

    private boolean goOrStop(){
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }

    private void printResult(){
        int biggest = 0;
        for (int i=0; i<namesArr.length; i++){
            if(forwardArr[i] > biggest){
                biggest = forwardArr[i];
            }
        }
        Deque<String> stack = new ArrayDeque<>();
        for(int j=0; j<namesArr.length; j++){
            if(forwardArr[j] == biggest){
                stack.addLast(namesArr[j]);
            }
        }
        System.out.print("최종 우승자 : " + stack.pop());
        while(!stack.isEmpty()){
            System.out.print(", " + stack.pop());
        }
    }
}

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String names = Console.readLine();
        String[] namesArr = names.split(",");
        for (String name : namesArr) {
            if (name.trim().length() > 5) {
                throw new IllegalArgumentException("[ERROR] 자동차 이름은 5자 이하만 가능합니다. (잘못된 이름: " + name.trim() + ")");
            }
        }
        System.out.println("시도할 횟수는 몇 회인가요?");
        String timesInput = Console.readLine(); // 입력값을 String으로 먼저 받음
        int times;
        try {
            times = Integer.parseInt(timesInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 유효한 숫자 형식이어야 합니다.", e);
        }
        if (times < 1) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 올바르지 않습니다.");
        }

        Racing racing = new Racing(namesArr, times);
        racing.gameResult();
    }
}
