package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RacingGame {
    //게임 시작 메서드
    public static void start(List<String> carNameList, int iter) {

        int cnt = 0;
        List<String> progress = new ArrayList<>();

        for (int i = 0; i < carNameList.size(); i++) {
            progress.add("");
        }

        System.out.println("\n실행결과");

        while (cnt < iter) {
            for (int i = 0; i < carNameList.size(); i++) {

                String carName = carNameList.get(i);

                Random random = new Random();
                int randNum = random.nextInt(10);
                boolean flag = (randNum >= 4);

                if (flag) {
                    progress.set(i, progress.get(i) + "-");
                }

                PrintResult.printCarProgress(carName, progress, i);
            }
            cnt++;
            PrintResult.printNewLine();
        }

        List<Integer> winnerIndexList = winnerIndex(progress);
        List<String> winnerList = getWinnerList(carNameList, winnerIndexList);
        PrintResult.printWinnerList(carNameList, winnerList);
    }

    //승자가 누구인지 List에서 인덱스를 찾는 메서드
    private static List<Integer> winnerIndex(List<String> progress) {
        List<Integer> winnerIndexList = new ArrayList<>();

        List<Integer> counts =
                progress.stream()
                        .map(s -> (int) s.chars().filter(ch -> ch == '-').count())
                        .toList();

        int maxCount = counts.stream()
                .mapToInt(i -> i)
                .max()
                .orElse(0);

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < counts.size(); i++) {
            if (counts.get(i) == maxCount) {
                result.add(i);
            }
        }
        return result;
    }

    //승자의 index를 가지고 있는 list를 통해 Winner의 이름 list를 찾는 메서드
    public static List<String> getWinnerList(List<String> carNameList, List<Integer> winnerIndexList) {
        List<String> winnerList = new ArrayList<>();
        for (int index : winnerIndexList) {
            winnerList.add(carNameList.get(index));
        }
        return winnerList;
    }
}
