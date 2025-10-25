package racingcar.client.task;

import java.util.List;
import racingcar.common.ClientRouter;
import racingcar.common.RouterName;

public class WinnerTask implements TaskRunnable {
    private final ClientRouter clientRouter;

    public WinnerTask(ClientRouter clientRouter) {
        this.clientRouter = clientRouter;
    }

    @Override
    public void run() {
        List<String> winners = clientRouter.getResponse(RouterName.WINNER, null, List.class);
        System.out.println("최종 우승자 : %s".formatted(String.join(", ", winners)));
    }

}
