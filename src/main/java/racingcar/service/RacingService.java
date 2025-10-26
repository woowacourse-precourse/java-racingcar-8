package racingcar.service;

import java.util.*;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Game;

public class RacingService {

    public RacingService(){}

    public RacingDto getAllRoundGameResult(List<String> carNameList, Integer rounds){
        List<Map<String, Integer>> result = new ArrayList<>();
        Game game=Game.buildGame(carNameList);
        for (int i = 1; i <= rounds; i++){
            game.playRound(pickRandomNumber(carNameList.size()));
            result.add(game.getGameResult());
        }
        List<String> winners = game.getWinners();
        return new RacingDto(result, winners);
    }

    public List<Integer> pickRandomNumber(int number){
        List<Integer> randomNumbers = new ArrayList<>();
        for (int i = 1; i<=number; i++){
            int randomNumber = Randoms.pickNumberInRange(0,9);
            randomNumbers.add(randomNumber);
        }
        return randomNumbers;
    }
}

