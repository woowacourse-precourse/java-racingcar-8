package racingcar.common;

import java.util.function.Function;

public interface ServerRouter {
    void addRoute(RouterName route, Function<String, Response> handlerCall);
}
