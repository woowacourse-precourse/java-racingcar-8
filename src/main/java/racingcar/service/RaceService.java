package racingcar.service;

import racingcar.domain.RaceCars;
import racingcar.domain.RaceWinner;
import racingcar.domain.RaceCar;
import racingcar.io.Output;
import racingcar.util.RaceUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static racingcar.util.RaceUtil.changeStringToNumber;
import static racingcar.vaild.Validation.*;

public class RaceService {

    // 경기 시작
    public void init(String raceCarNames, String rab) {
        int numberRab = changeStringToNumber(rab);
        isRab(numberRab);
        isNotPlus(numberRab);

        isEmptyCars(raceCarNames);
        RaceCars raceCars = new RaceCars(splitCars(raceCarNames));

        Output.RaceTitle();
        for (int i = 0; i < numberRab; i++) {
            raceCars.moveAll();
            Output.RaceDetail(raceCars.getCars());
        }

        // 우승자 구하기
        List<RaceCar> winners = raceCars.findWinners();
        String winnerNames = formatWinnerNames(winners);
        RaceWinner raceWinner = new RaceWinner(winnerNames);
        Output.RaceResult(raceWinner);
    }

    private String formatWinnerNames(List<RaceCar> winners) {
        return winners.stream()
                .map(RaceCar::getCar)
                .collect(Collectors.joining(", "));
    }


    private List<RaceCar> splitCars(String raceCarNames) {
        List<String> carNames = Arrays.stream(raceCarNames.split(","))
                .map(String::trim)
                .toList();

        validateDuplicateCarNames(carNames);
        return getRaceCars(carNames);
    }

    private static List<RaceCar> getRaceCars(List<String> carNames) {
        List<RaceCar> carList = new ArrayList<>();
        for (String carName : carNames) {
            isCarName(carName);
            carList.add(new RaceCar(carName, 0));
        }
        return carList;
    }

}
