package org.ttw.webserver;

public class PostHandler implements RequestHandler {
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String OK = "200";

    @Override
    public void handle(HttpRequest httpRequest, HttpResponse httpResponse) {

        String prefix = "org.ttw.webserver.";
        String action = prefix + httpRequest.getUrl().replace("/","");
        System.out.println(action);
        Class clazz = null;
        try {
            clazz = Class.forName(action);
            HttpServerAction act = (HttpServerAction) clazz.newInstance();
            act.handle(httpRequest,httpResponse);
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        httpResponse.setStatusCode(OK);
        httpResponse.addHeader(CONTENT_TYPE,"text/html");
        httpResponse.setCreateHttpRequest("HTTP/1.1");
    }

}
