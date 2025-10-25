package racingcar.client;

import java.util.List;
import racingcar.client.task.CustomConsole;
import racingcar.client.task.NPlayTask;
import racingcar.client.task.PlayTask;
import racingcar.client.task.SaveCarTask;
import racingcar.client.task.TaskRunnable;
import racingcar.client.task.WinnerTask;
import racingcar.common.CommonConfig;

public class ClientConfig {
    private CustomConsole getConsole(){
        return new CustomConsole();
    }
    private PlayTask getPlayTask(CommonConfig commonConfig) {
        return new PlayTask(commonConfig.getClientRouter());
    }
    private List<TaskRunnable> getTaskRunnable(CustomConsole customConsole,CommonConfig config) {
       return List.of(
               new SaveCarTask(customConsole, config.getClientRouter())
               ,new NPlayTask(customConsole, getPlayTask(config))
               , new WinnerTask(config.getClientRouter())
       );
    }

    public Client getClient(CommonConfig config) {
        try (CustomConsole customConsole = getConsole()) {
            return new Client(getTaskRunnable(customConsole,config));
        }
    }
}
