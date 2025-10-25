package racingcar.service;

import racingcar.domain.Game;

import java.util.List;
import java.util.Map;

public class RacingDto {
    private List<Map<String,Integer>> gameHistory;
    private List<String> winners;

    public RacingDto(List<Map<String,Integer>> history, List<String> winner){
        this.gameHistory = history;
        this.winners = winner;
    }

    public List<Map<String,Integer>> getGameHistory(){
        return gameHistory;
    }
    public List<String> getWinners(){
        return winners;
    }
}
