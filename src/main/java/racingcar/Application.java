package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.Arrays;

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
        int length = namesArr.length;
        for(int i=0; i<times; i++){
            for(int j = 0; j < length; j++){
                if(goOrStop()) forwardArr[j]++;
                System.out.println(namesArr[j] + " : " + "-".repeat(forwardArr[j]));
            }
            System.out.println();
        }
    }

    private boolean goOrStop(){
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String names = Console.readLine();
        String[] namesArr = names.split(",");
        System.out.println("시도할 횟수는 몇 회인가요?");
        int times = Integer.parseInt(Console.readLine());

        Racing racing = new Racing(namesArr, times);
        racing.gameResult();
    }
}
