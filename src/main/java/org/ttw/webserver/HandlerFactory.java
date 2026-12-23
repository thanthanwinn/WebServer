package org.ttw.webserver;

import java.util.HashMap;

public class HandlerFactory {

    RequestHandler defaultHandler = new GetHandler();
    HashMap<String,RequestHandler> handers = new HashMap<>();

    public  HandlerFactory(){
        this.handers.put("GET",new GetHandler());
        this.handers.put("POST",new PostHandler());
    }


    public RequestHandler getHandler(String httpMethod) {
        var handler =   handers.get(httpMethod);
        if (handler == null){
            handler = defaultHandler;
        }
        return handler;
    }
}
