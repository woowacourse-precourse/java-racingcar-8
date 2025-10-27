package racingcar.fixture;

import java.util.List;

public final class RacingFixture {

    private RacingFixture() {
    }

    public final static String CAR1_NAME = "car1";
    public final static String CAR2_NAME = "car2";
    public final static String CAR3_NAME = "car3";
    public final static String CAR4_NAME = "car4";

    public final static List<Boolean> CAR1_MOVE = List.of(true, false, true, false);
    public final static List<Boolean> CAR2_MOVE = List.of(true, true, true, false);
    public final static List<Boolean> CAR3_MOVE = List.of(false, false, false, true);
    public final static List<Boolean> CAR4_MOVE = List.of(true, false, true, true);

    public final static int TRY_COUNT = CAR1_MOVE.size();

    public final static List<String> WINNER_NAMES = List.of(CAR2_NAME, CAR4_NAME);

}
