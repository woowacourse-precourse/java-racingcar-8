package racingcar.common;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class RouterImpl implements Router {
    private final Map<RouterName, Function<String, Response>> routers;

    public RouterImpl() {
        this(new HashMap<>());
    }
    public RouterImpl(Map<RouterName, Function<String, Response>> routers) {
        this.routers = routers;
    }

    @Override
    public void addRoute(RouterName route, Function<String, Response> handlerCall) {
        if(this.routers.containsKey(route)) {
            throw new IllegalArgumentException("라우팅은 안겹치게 해주세요. 모호해요.");
        }
        routers.put(route, handlerCall);
    }

    @Override
    public  <T> T getResponse(RouterName route,String request,Class<T> type) {
        if(route==null||routers.get(route) == null) {
            throw new IllegalArgumentException("라우팅이 안된 경우를 접근함. 필요시 추가후에 넣으세요");
        }
        return type.cast(routers.get(route).apply(request).getResult());
     }
}
