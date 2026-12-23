package webserver;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;
import org.ttw.webserver.HandlerFactory;
import org.ttw.webserver.HttpRequest;
import org.ttw.webserver.HttpRequestProcessor;
import org.ttw.webserver.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HttpRequestProcessorTest {
    HandlerFactory factory = new HandlerFactory();

    @Test
    public void testHandleRequest() {
        HttpRequest httpRequest = createHttpRequest("GET","/");

        HttpRequestProcessor handler = new HttpRequestProcessor(factory);
        HttpResponse response = new HttpResponse();
        handler.handleRequest(httpRequest,response);

        assertEquals("200",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getCreateHttpRequest());
        assertEquals("OK",response.getStatusCodeDescription());
        assertEquals("text/html",response.getValue("Content-Type"));
        assertTrue(response.getBody().contains("HelloWorld"));
    }

    @Test
    void testHandleCSS() {
        HttpRequest httpRequest = createHttpRequest("GET","/style.css");

        HttpRequestProcessor handler = new HttpRequestProcessor(factory);
        HttpResponse response = new HttpResponse();
        handler.handleRequest(httpRequest,response);

        assertEquals("200",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getCreateHttpRequest());
        assertEquals("OK",response.getStatusCodeDescription());
        assertEquals("style/css",response.getValue("Content-Type"));
        assertTrue(response.getBody().contains("color:green"));
    }

   @Test
    void testHandleNotFound() {
       HttpRequest httpRequest = createHttpRequest("GET","/helo.html");

       HttpRequestProcessor handler = new HttpRequestProcessor(factory);
       HttpResponse response = new HttpResponse();
       response = handler.handleRequest(httpRequest,response);

        assertEquals("500",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getCreateHttpRequest());
        assertEquals("Internal Server Error",response.getStatusCodeDescription());

    }

    @Test
    void testHandlePost() {
        HttpRequest httpRequest = createHttpRequest("POST","/HelloWorld");

        HttpRequestProcessor handler = new HttpRequestProcessor(factory);
        HttpResponse response = new HttpResponse();
         response = handler.handleRequest(httpRequest,response);

        String body = response.getBody();
        assertEquals("200",response.getStatusCode());
        assertEquals("text/html",response.getValue("Content-Type"));
        assertTrue(body.contains("HelloWorld"));
    }

    @Test
    void testHandlePostAnother() {
        HttpRequest httpRequest = createHttpRequest("POST","/Another");

        HttpRequestProcessor handler = new HttpRequestProcessor(factory);
        HttpResponse response = new HttpResponse();
         response = handler.handleRequest(httpRequest,response);

        String body = response.getBody();
        assertEquals("200",response.getStatusCode());
        assertEquals("text/html",response.getValue("Content-Type"));
        assertTrue(body.contains("Another"));

    }

    private static @NonNull HttpRequest createHttpRequest(String httpMethod,String url) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setHttpMethod(httpMethod);
        httpRequest.setUrl(url);
        httpRequest.setCreateHttpRequest("HTTP/1.1");
        return httpRequest;
    }
}
