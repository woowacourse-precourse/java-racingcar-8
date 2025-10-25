package racingcar;

import racingcar.client.ClientConfig;
import racingcar.common.CommonConfig;
import racingcar.server.ServerConfig;

public class ApplicationRunner {
    private ApplicationRunner() {
    }
    static void run() {
        CommonConfig commonConfig = new CommonConfig();
        ServerConfig serverConfig = new ServerConfig();
        serverConfig.addRouter(commonConfig);

        ClientConfig clientConfig = new ClientConfig();
        clientConfig.getClient(commonConfig).start();
    }
}
