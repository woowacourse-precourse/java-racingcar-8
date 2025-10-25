package racingcar.controller;

import racingcar.domain.Game;
import racingcar.exception.Validator;
import racingcar.service.RacingDto;
import racingcar.service.RacingService;
import java.util.List;
import java.util.Map;

public class RacingController {
    private View view;
    private RacingService racingService;

    public RacingController(View view, RacingService racingService){
        this.view = view;
        this.racingService = racingService;
    }

    // Controller의 메인 함수
    public void doRacingGame(){
        String carNameString = view.requestCarName();
        List<String> carNameList = splitCarName(carNameString);
        Integer tryNumber = view.requestTryNumber();
        RacingDto racingDto = racingService.getAllRoundGameResult(carNameList, tryNumber);
        List<Map<String, Integer>> gameHistory = racingDto.getGameHistory();
        List<String> winnerList = racingDto.getWinners();
        String finalWinner = String.join(", ",winnerList);
        view.printResult(gameHistory,finalWinner);
    }

    public List<String> splitCarName(String carNameString){
        List<String> carNameList = List.of(carNameString.split(","));
        Validator.validateCarNameIsUnique(carNameList);
        return carNameList;
    }
}


