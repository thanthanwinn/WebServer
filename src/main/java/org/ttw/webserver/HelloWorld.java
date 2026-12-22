package org.ttw.webserver;

public class HelloWorld extends HttpServerAction{
    @Override
    public void handle(HttpRequest request, HttpResponse response) {
        response.setStatusCode("200");
        response.setBody("HelloWorld");
        response.addHeader("Content-Type","text/html");
    }
}
