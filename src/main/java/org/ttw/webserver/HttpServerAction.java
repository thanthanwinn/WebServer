package org.ttw.webserver;

public abstract class HttpServerAction {
    public abstract void handle(HttpRequest request,HttpResponse response);
}
