package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class RaceOutputView {

    public static void printWinners(List<Car> winners) {
        System.out.println("최종 우승자 : " + getWinnersNames(winners));
    }

    public static String getWinnersNames(List<Car> winners) {
        int maxPosition = winners.getFirst().getPosition();
        maxPosition = getMaxPosition(winners, maxPosition);
        StringBuilder winnersNames = getWinnersNames(winners, maxPosition);
        return winnersNames.toString();
    }

    private static StringBuilder getWinnersNames(List<Car> winners, int maxPosition) {
        StringBuilder winnersNames = new StringBuilder();
        for (Car winner : winners) {
            appendName(maxPosition, winner, winnersNames);
        }
        return winnersNames;
    }

    private static void appendName(int maxPosition, Car winner, StringBuilder winnersNames) {
        if (winner.getPosition() == maxPosition) {
            appendNameWithComma(winner, winnersNames);
        }
    }

    private static void appendNameWithComma(Car winner, StringBuilder winnersNames) {
        if (winnersNames.length() > 0) {
            winnersNames.append(", ");
        }
        winnersNames.append(winner.getName());
    }

    private static int getMaxPosition(List<Car> winners, int maxPosition) {
        for (Car winner : winners) {
            maxPosition = getMaxPosition(maxPosition, winner);
        }
        return maxPosition;
    }

    private static int getMaxPosition(int maxPosition, Car winner) {
        if(winner.getPosition() > maxPosition) {
            maxPosition = winner.getPosition();
        }
        return maxPosition;
    }
}
