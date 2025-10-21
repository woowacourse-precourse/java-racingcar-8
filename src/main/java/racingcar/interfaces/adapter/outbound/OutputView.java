package racingcar.interfaces.adapter.outbound;

import java.util.List;

public class OutputView {
    public void racingCarNamePrompt() {
        System.out.println(OutputMessages.RACING_CAR_NAME_PROMPT.getFormatObject());
    }
    public void racingCarMovePrompt() {
        System.out.println(OutputMessages.RACING_CAR_MOVE_PROMPT.getFormatObject());
    }
    public void racingInfo(RaceResultDto raceResultDto) {
        raceResultDto.snapshotDtos().forEach(this::displaySnapshot);
        System.out.print(OutputMessages.RACING_WINNER_DISPLAY.getFormatObject(raceResultDto.winners()));
    }
    private void displaySnapshot(List<SnapshotDto> snapshotDtos) {
        snapshotDtos.forEach(snapshot -> {
            String hyphen = convert(snapshot.moveCount());
            System.out.print(OutputMessages.RACING_DISPLAY.getFormatObject(snapshot.name(), hyphen));
        });
        System.out.println();
    }
    private String convert(int count) {
        return "-".repeat(count);
    }

}
