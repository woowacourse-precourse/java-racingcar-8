package racingcar.utility;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;
import racingcar.dto.CarRacingRecord;
import racingcar.model.Car;

public class Ranker {

    private static final Logger logger = Logger.getLogger(Ranker.class.getName());

    private Ranker() {
    }

    public static List<CarRacingRecord> updatedCarRecord(List<Car> currentCarPositions) {
        var updatedRankings = new ArrayList<>(currentCarPositions);
        updatedRankings.sort(Comparator.comparingInt(Car::getCurrentDistance).reversed());
        return getCarRacingRecords(updatedRankings);
    }

    private static List<CarRacingRecord> getCarRacingRecords(ArrayList<Car> updatedRankings) {
        var rankingOfCarNumber = new ArrayList<CarRacingRecord>();
        int rank = 1;
        markCarRanking(updatedRankings, rankingOfCarNumber, rank);
        return rankingOfCarNumber;
    }

    private static void markCarRanking(ArrayList<Car> updatedRankings,
        ArrayList<CarRacingRecord> rankingOfCarNumber, int rank) {
        rankingOfCarNumber.add(
            new CarRacingRecord(updatedRankings.getFirst().getDriverName(), rank));
        for (int i = 1; i < updatedRankings.size(); i++) {
            var previousCar = updatedRankings.get(i - 1);
            var currentCar = updatedRankings.get(i);
            rank = getUpdatedRank(rank, previousCar, currentCar);
            rankingOfCarNumber.add(
                new CarRacingRecord(updatedRankings.get(i).getDriverName(), rank));
        }
    }

    private static int getUpdatedRank(int rank, Car previousCar, Car currentCar) {
        if (!previousCar.getCurrentDistance().equals(currentCar.getCurrentDistance())) {
            rank++;
        }
        return rank;
    }

    public static List<String> getWinners(List<CarRacingRecord> racingRecords) {
        List<String> winners = new ArrayList<>();
        for (CarRacingRecord r : racingRecords) {
            if (r.ranking() == 1) {
                winners.add(r.name());
            }
        }
        return winners;
    }
}
