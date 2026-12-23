package org.ttw.webserver;

public interface RequestHandler {

    void handle(HttpRequest request, HttpResponse response);
}
