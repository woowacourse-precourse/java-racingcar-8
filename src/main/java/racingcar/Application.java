package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {

    private static void movement(String[] carNames, int[] move, int count){
        for(int i = 0 ; i < count ; i++){
            for(int j = 0 ; j < carNames.length ; j++){

                int num = Randoms.pickNumberInRange(0, 9);

                System.out.print(carNames[j]+" : ");

                if (num >= 4) {   // 무작위 값이 4 이상일 경우
                    move[j]++;
                }

                for(int k = 0; k < move[j] ; k++){  // 이동 출력
                    System.out.print("-");
                }
                System.out.print("\n");
            }
            System.out.print("\n");
        }
    }

    private static List<String> whoIsWinner(String[] carNames, int[] move){
        int max = -1;
        List<String> winner = new ArrayList<>();

        for(int i = 0 ; i < move.length ; i++){
            if(max < move[i]){
                max = move[i];
            }
        }

        for(int i = 0 ; i < move.length ; i++){
            if(max == move[i]){
                winner.add(carNames[i]);
            }
        }

        return winner;
    }

    private static List<String> solution(String rawCarNames, int count){

        String[] carNames = rawCarNames.split(","); // 자동차 string 배열
        int[] move = new int[carNames.length];  // 자동차 개수와 같은 크기의 int 배열

        movement(carNames, move, count);

        return whoIsWinner(carNames, move);
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawCarNames = readLine();  // 경주할 자동차 이름
        System.out.println("시도할 횟수는 몇 회인가요?");
        int count = Integer.parseInt(readLine()); // 시도할 횟수 입력

        List<String> result = solution(rawCarNames, count);

        // 출력 양식
        System.out.print("최종 우승자 : ");
        for(int i=0;i< result.size()-1;i++){
            System.out.print(result.get(i)+", ");
        }
        System.out.print(result.get(result.size()-1));
    }
}
