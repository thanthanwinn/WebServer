package org.ttw.webserver;

public class HttpRequestProcessor {

    HandlerFactory handlerFactory;
    public HttpRequestProcessor(HandlerFactory factory){
        this.handlerFactory = factory;
    }



    public HttpResponse handleRequest(HttpRequest request, HttpResponse response) {
      var handler = handlerFactory.getHandler(request.httpMethod);
      handler.handle(request,response);
      return  response;
    }










}
