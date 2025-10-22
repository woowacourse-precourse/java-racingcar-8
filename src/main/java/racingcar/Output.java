package racingcar;

import java.util.ArrayList;
import java.util.HashMap;

public class Output {
    //TODO: 게임에서 받은 데이터를 기반으로 결과 값 출력


    private static void printGameHelper() {

    }

    public static void printGame(ArrayList<String> members,HashMap<String, ArrayList<Boolean>> history) {

        // assume that all members have the same arraylist length
        int attempts = history.get(members.getFirst()).size();

        for(int i = 0 ; i < attempts; i++){
            //TODO: 값에 따라 어떻게 표시할지
            for(String car : members){
                String output = String.format("");
            }
        }


    }

    public static void printWinner(ArrayList<String> winners) {
        System.out.println("최종 우승자: " + String.join(",", winners));
    }

    public static void printResult(ArrayList<String> members, HashMap<String, ArrayList<Boolean>> history, ArrayList<String> winners) {
        System.out.println("실행 결과");
        printGame(members,history);
        System.out.println();
        printWinner(winners);
    }
}
