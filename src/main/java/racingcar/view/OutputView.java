package racingcar.view;

import racingcar.dto.RaceResult;

public class OutputView {

    public static void printRaceResult(RaceResult raceResult) {
        System.out.println();
        System.out.println("실행 결과");

        raceResult.roundResults().forEach(roundResult -> {
            roundResult.players()
                    .forEach(player -> System.out.println(player.name() + " : " + "-".repeat(player.position())));
            System.out.println();
        });

        String winerNamesForPrinting = String.join(", ", raceResult.winners());
        System.out.println("최종 우승자 : " + winerNamesForPrinting);
    }
}
