package racingcar;

import java.util.ArrayList;
import java.util.HashMap;

public class GameOutput {

    private static final char PRINT_SIGN= '-';
    private static void printHistorySetter(ArrayList<Car> members, HashMap<String, String> printHistory) {
        for (Car car : members) { // 더 좋은방법이 있나?
            printHistory.put(car.getName(), "");
        }
    }

    private static void printGameHelper(Car car,int curr,HashMap<String, String> printHistory) {
        String name = car.getName();
        if(car.getHistory().get(curr)){ // 움직였을때 string을 업데이트 한다
            String prev = printHistory.get(name);
            StringBuilder bf = new StringBuilder(prev);
            printHistory.put(name,bf.append(PRINT_SIGN).toString());
        }

        System.out.println(name+" : "+printHistory.get(name));
    }

    public static void printGame(ArrayList<Car>members,int attempts) {

        HashMap<String, String> printHistory = new HashMap<>();
        printHistorySetter(members, printHistory);

        for (int i = 0; i < attempts; i++) {
            for (Car car : members) {
                printGameHelper(car,i,printHistory);
            }
            System.out.println();
        }


    }

    public static void printWinner(ArrayList<String> winners) {
        System.out.println("최종 우승자 : " + String.join(",", winners));
    }

    public static void printResult(ArrayList<Car> members,ArrayList<String> winners,int attempts) {
        System.out.println("실행 결과");
        printGame(members, attempts);
        printWinner(winners);
    }
}
