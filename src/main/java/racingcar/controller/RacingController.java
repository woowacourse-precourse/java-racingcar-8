package racingcar.controller;

import racingcar.exception.Validator;
import racingcar.service.RacingService;
import java.util.List;

public class RacingController {
    private View view;
    private RacingService racingService;

    public RacingController(View view, RacingService racingService){
        this.view=view;
        this.racingService=racingService;
    }

    // Controller의 메인 함수
    public void doRacingGame(){
        String carNameString=view.requestCarName();
        List<String> carNameList=splitCarName(carNameString);
        Integer tryNumber=view.requestTryNumber();
        String gameHistory=racingService.getGameHistory(carNameList,tryNumber);
        String finalWinner=racingService.getWinners();
        view.printResult(gameHistory,finalWinner);
    }

    public List<String> splitCarName(String carNameString){
        List<String> carNameList = List.of(carNameString.split(","));
        Validator.validateCarNameIsUnique(carNameList);
        return carNameList;
    }





}


