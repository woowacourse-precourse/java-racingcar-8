package racingcar;
import camp.nextstep.edu.missionutils.Console;

class Racing{
    private String[] namesArr;
    private int times;
    private Integer[] forwardArr;

    Racing(String[] namesArr, int times){
        this.namesArr = namesArr;
        this.times = times;
        this.forwardArr = new Integer[namesArr.length];
    }

    public void gameResult(){
        System.out.println("\n실행 결과");
        int length = namesArr.length;
        for(int i=0; i<times; i++){
            for(int j = 0; j < length; j++){
                System.out.println(namesArr[j] + " : ");
            }
            System.out.println();
        }
    }

    public void print(){
        System.out.println();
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
