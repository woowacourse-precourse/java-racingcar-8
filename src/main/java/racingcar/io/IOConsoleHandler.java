package racingcar.io;

import static racingcar.io.Message.RENDER_ROUND_HISTORY_MESSAGE;
import static racingcar.io.Message.RENDER_WINNER_MESSAGE;
import static racingcar.io.Message.REQUEST_CAR_NAMES_MESSAGE;
import static racingcar.io.Message.REQUEST_TRY_COUNT_MESSAGE;

import camp.nextstep.edu.missionutils.Console;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;
import racingcar.service.dto.RoundHistory;

public class IOConsoleHandler implements IOHandler {

    private static final String LINE_BREAK = "\n";
    private static final String MOVE = "-";
    private static final String WINNER_JOIN_TEXT = ", ";

    public String getCarNames(){
        System.out.println(REQUEST_CAR_NAMES_MESSAGE.getDisplayText());
        return Console.readLine();
    }

    public int getTryCount(){
        try {
            System.out.println(REQUEST_TRY_COUNT_MESSAGE.getDisplayText());
            int tryCount = Integer.parseInt(Console.readLine());
            if(tryCount <= 0){
                throw new IllegalArgumentException("invalid try count");
            }
            return tryCount;
        }catch (Exception e){
            throw new IllegalArgumentException("invalid try count");
        }
    }

    @Override
    public void renderRoundHistory(RoundHistory roundHistory) {
        Map<RacingCar, List<Boolean>> roundHistoryByRacingCar = roundHistory.value();
        Map<RacingCar, Integer> moveCountByRacingCar = createMoveCountByRacingCar(roundHistoryByRacingCar);
        int totalRound = roundHistoryByRacingCar.values().stream().findFirst().map(List::size).orElse(0);

        StringBuilder raceHistoryStringBuilder = new StringBuilder(RENDER_ROUND_HISTORY_MESSAGE.getDisplayText()).append(LINE_BREAK);
        for (int currentRound = 0; currentRound < totalRound; currentRound++){
            raceHistoryStringBuilder
                .append(processAndRenderOneRound(currentRound, moveCountByRacingCar, roundHistoryByRacingCar))
                .append(LINE_BREAK);
        }
        System.out.print(raceHistoryStringBuilder);
    }

    private String processAndRenderOneRound(
        int currentRound,
        Map<RacingCar, Integer> moveCountByRacingCar,
        Map<RacingCar, List<Boolean>> roundHistoryByRacingCar
    ){
        StringBuilder roundStringBuilder = new StringBuilder();
        for (Map.Entry<RacingCar, List<Boolean>> currentRacingCarHistory : roundHistoryByRacingCar.entrySet()) {
            RacingCar currentCar = currentRacingCarHistory.getKey();
            Integer moveCount = moveCountByRacingCar.get(currentCar);
            Boolean isMove = currentRacingCarHistory.getValue().get(currentRound);
            if(isMove){
                moveCountByRacingCar.put(currentCar, ++moveCount);
            }
            roundStringBuilder.append(getRoundString(currentCar, moveCount));
        }
        return roundStringBuilder.toString();
    }

    private String getRoundString(RacingCar racingCar, int moveCount){
        return racingCar.getName() + " : " + MOVE.repeat(moveCount) + LINE_BREAK;
    }

    private Map<RacingCar, Integer> createMoveCountByRacingCar(
        Map<RacingCar, List<Boolean>> roundHistoryByRacingCar
    ) {
        Map<RacingCar, Integer> moveCountByRacingCar = new HashMap<>(roundHistoryByRacingCar.size());
        for (Map.Entry<RacingCar, List<Boolean>> entry : roundHistoryByRacingCar.entrySet()) {
            moveCountByRacingCar.put(entry.getKey(), 0);
        }
        return moveCountByRacingCar;
    }

    @Override
    public void renderWinners(RacingCars winners) {
        String winnerNames = winners.value().stream()
            .map(RacingCar::getName)
            .collect(Collectors.joining(WINNER_JOIN_TEXT));
        System.out.println(RENDER_WINNER_MESSAGE.getDisplayText() + winnerNames);
    }
}
