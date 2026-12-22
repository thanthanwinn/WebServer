package org.ttw.webserver;

public class Another extends HttpServerAction{
    @Override
    public void handle(HttpRequest request, HttpResponse response) {
        response.setStatusCode("200");
        response.setBody("Another");
        response.addHeader("Content-Type","text/html");
    }
}
