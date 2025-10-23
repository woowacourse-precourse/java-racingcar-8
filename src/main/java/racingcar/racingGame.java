package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class racingGame {
    public static void start(List<String> carNameList, int iter){

        int cnt = 0;
        List<String> progress = new ArrayList<>();

        for (int i = 0; i < carNameList.size(); i++) {
            progress.add("");
        }

        System.out.println("\n실행결과");

        while(cnt<iter){
            for(int i=0; i<carNameList.size(); i++){

                String carName = carNameList.get(i);

                Random random = new Random();
                int randNum = random.nextInt(10);
                boolean flag = (randNum >= 4);

                if(flag){
                    progress.set(i,progress.get(i)+"-");
                }
                System.out.println(carName + " : " + progress.get(i));

            }
            cnt++;
            System.out.print("\n");
        }

        List<Integer> winnerIndexList = winnerIndex(progress);
        printWinnerList(carNameList, winnerIndexList);
    }

    private static List<Integer> winnerIndex(List<String> progress){
        List<Integer> winnerIndexList = new ArrayList<>();

        List<Integer> counts =
                progress.stream()
                .map(s -> (int) s.chars().filter(ch -> ch == '-').count())
                .toList();

        int maxCount = counts.stream().mapToInt(i -> i).max().orElse(0);

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < counts.size(); i++) {
            if (counts.get(i) == maxCount) {
                result.add(i);
            }
        }
        return result;
    }

    private static void printWinnerList(List<String> carNameList, List<Integer> winnerIndexList){
        List<String> winnerList = new ArrayList<>();
        for(int i=0; i<winnerIndexList.size(); i++){
            winnerList.add(carNameList.get(winnerIndexList.get(i)));
        }
        System.out.print("최종 우승자 : ");
        for(int i=0; i<winnerList.size(); i++){
            if(i == winnerList.size()-1) {
                if(i == 0){
                    System.out.print(winnerList.get(i));
                }
                else{
                    System.out.print(" "+winnerList.get(i));
                }
            }
            else{
                if(i == 0){
                    System.out.print(winnerList.get(i)+ ",");
                }
                else {
                    System.out.print(" " + winnerList.get(i) + ",");
                }
            }
        }
    }
}
