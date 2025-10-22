package racingcar.client.task;

import java.util.List;
import racingcar.common.CarResponse;
import racingcar.common.ClientRouter;
import racingcar.common.RouterName;

public class PlayTask implements TaskRunnable{
    private final ClientRouter clientRouter;
    public PlayTask(ClientRouter router) {
        clientRouter= router;
    }

    @Override
    public void run() {
        runImpl();
    }

    private void runImpl() {
        List<CarResponse> response = clientRouter.getResponse(RouterName.PLAY,null, List.class);
        for (CarResponse car : response) {
            System.out.println("%s : %s".formatted(car.getName(), "-".repeat(car.getPosition())));
        }
        System.out.println();
    }
}
