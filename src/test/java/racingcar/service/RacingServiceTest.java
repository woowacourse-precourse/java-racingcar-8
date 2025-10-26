package racingcar.service;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import racingcar.service.RacingDto;
import racingcar.service.RacingService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

public class RacingServiceTest  extends NsTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 게임_기록_기능_테스트() {
        RacingService racingService=new RacingService();
                assertRandomNumberInRangeTest(
                () -> {
                    RacingDto result = racingService.getAllRoundGameResult(List.of("pobi","woni"),2);
                    Map<String,Integer> expectedHistory = new LinkedHashMap<>();
                    expectedHistory.put("pobi", 1);
                    expectedHistory.put("woni", 0);
                    List<String> expectedWinners = List.of("pobi");
//                    System.out.println(result);
                    assertThat(result.getGameHistory().get(0)).containsExactlyEntriesOf(expectedHistory);
                    assertThat(result.getWinners()).containsExactlyElementsOf(expectedWinners);
                },
                MOVING_FORWARD, STOP
        );
    }

    @Override
    public void runMain(){
        RacingService racingService = new RacingService();
    }
}
