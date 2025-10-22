package racingcar.client;

import java.util.List;
import racingcar.client.task.CustomConsole;
import racingcar.client.task.SaveTask;
import racingcar.client.task.TaskRunnable;
import racingcar.common.CommonConfig;

public class ClientConfig {
    private CustomConsole getConsole(){
        return new CustomConsole();
    }
    private List<TaskRunnable> getTaskRunnable(CommonConfig config) {
       return List.of(new SaveTask(getConsole(),config.getClientRouter()));
    }

    public Client getClient(CommonConfig config) {
        return new Client(getTaskRunnable(config));
    }
}
