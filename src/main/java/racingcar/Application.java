package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {

    private static void movement(String[] carNames, int[] move){
        for(int i = 0 ; i < carNames.length ; i++){

            int num = Randoms.pickNumberInRange(0, 9);

            System.out.print(carNames[i]+" : ");

            if (num >= 4) {   // 무작위 값이 4 이상일 경우
                move[i]++;
            }

            for(int k = 0; k < move[i] ; k++){  // 이동 출력
                System.out.print("-");
            }
            System.out.print("\n");
        }
    }

    private static void tryMove(String[] carNames, int[] move, int count){
        for(int i = 0 ; i < count ; i++){

            movement(carNames, move);

            System.out.print("\n");
        }
    }

    private static List<String> whoIsWinner(String[] carNames, int[] move){
        int max = -1;
        int idx = 0;
        List<String> winner = new ArrayList<>();

        for(int i = 0; i < move.length; i++){
            if(max < move[i]){
                max = move[i];
            }
        }

        for(int i = 0; i < move.length ; i++){
            if(max == move[i]){
                winner.add(carNames[i]);
            }
        }

        return winner;
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawCarNames = readLine();  // 경주할 자동차 이름

        String[] carNames = rawCarNames.split(","); // 자동차 string 배열

        // 자동차 이름이 5글자 이하인지 확인
        for(int i=0;i< carNames.length;i++){
            if(carNames[i].length() > 5){
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }

        int[] move = new int[carNames.length];  // 자동차 개수와 같은 크기의 int 배열

        System.out.println("시도할 횟수는 몇 회인가요?");
        int count = 0;
        try{
            count = Integer.parseInt(readLine()); // 시도할 횟수 입력
            if(count < 0){
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수형 변환 실패");
        }

        tryMove(carNames, move, count);

        List<String> result = whoIsWinner(carNames, move);

        // 출력 양식
        System.out.print("최종 우승자 : ");
        for(int i=0;i< result.size()-1;i++){
            System.out.print(result.get(i)+", ");
        }
        System.out.print(result.get(result.size()-1));
    }
}
