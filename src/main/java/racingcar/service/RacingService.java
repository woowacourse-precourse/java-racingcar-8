package racingcar.service;

import racingcar.controller.Message;
import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Game;

public class RacingService {

    public RacingService(){}
    public String getGameHistory(List<String> carNameList,Integer tryNumber){
        String gameHistory = "";
        Game game=Game.buildGame(carNameList);

        for (int i = 1; i <= tryNumber; i++){
            List<Integer> randomNumbers = pickRandomNumber(tryNumber);
            game.playRound(randomNumbers);
//            for (Car car : cars){
//                int randomNumber = Randoms.pickNumberInRange(0,9);
//                car.updatePosition(randomNumber);
//                String positionDrawing = "-".repeat(car.getCarPosition());
//                String nowPostition = String.format(Message.PRINT_CAR_RECORD, car.getCarName(),positionDrawing);
//                gameHistory = gameHistory + "\n"+nowPostition;
//            }
//            gameHistory = gameHistory + "\n";
        }
        // 게임 우승자 정하기
        game.calculateWinners();
        List<String> winnerList = game.getWinners();
        String winners = String.format(Message.PRINT_FINAL_WINNER, String.join(", ", winnerList));
        gameHistory += winners;
        return gameHistory;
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

