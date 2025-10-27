package domain;

import java.util.ArrayList;
import java.util.List;

public class WinnerDisplay {
    public static void displayWinner(Car[] cars) {
        int maxScore = getMaxScore(cars);

        List<Car> winnerList = getWinnerList(cars, maxScore);

        System.out.println("최종 우승자 : " + getWinnerString(winnerList));
    }

    private static List<Car> getWinnerList(Car[] cars, int maxScore) {
        List<Car> winnerList = new ArrayList<>();

        for (Car car : cars) {
            if (car.getMoveCount() == maxScore) {
                winnerList.add(car);
            }
        }

        return winnerList;
    }

    private static int getMaxScore(Car[] cars) {
        int maxScore = 0;

        for (Car car : cars) {
            if (car.getMoveCount() > maxScore) {
                maxScore = car.getMoveCount();
            }
        }

        return maxScore;
    }

    private static String getWinnerString(List<Car> winnerList) {
        StringBuilder winnerString = new StringBuilder();

        for (int i = 0; i < winnerList.size(); i++) {
            if (i != winnerList.size() - 1) {
                winnerString.append(winnerList.get(i).getName() + ", ");
            } else {
                winnerString.append(winnerList.get(i).getName());
            }
        }

        return winnerString.toString();
    }
}
