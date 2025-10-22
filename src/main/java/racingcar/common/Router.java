package racingcar.common;

import java.util.function.Function;

public interface Router {
    void addRoute(RouterName route, Function<String, Response> handlerCall);
    <T> T getResponse(RouterName route,String request,Class<T> type);
}
