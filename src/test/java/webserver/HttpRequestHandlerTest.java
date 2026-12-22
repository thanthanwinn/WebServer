package webserver;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;
import org.ttw.webserver.HttpRequest;
import org.ttw.webserver.HttpRequestHandler;
import org.ttw.webserver.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HttpRequestHandlerTest {
    @Test
    public void testHandleRequest() {
        HttpRequest httpRequest = createHttpRequest("GET","/");

        HttpRequestHandler handler = new HttpRequestHandler();
        HttpResponse response = handler.handle(httpRequest);

        assertEquals("200",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getCreateHttpRequest());
        assertEquals("OK",response.getStatusCodeDescription());
        assertEquals("text/html",response.getValue("Content-Type"));
        assertTrue(response.getBody().contains("HelloWorld"));
    }

    @Test
    void testHandleCSS() {
        HttpRequest httpRequest = createHttpRequest("GET","/style.css");

        HttpRequestHandler handler = new HttpRequestHandler();
        HttpResponse response = handler.handle(httpRequest);

        assertEquals("200",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getCreateHttpRequest());
        assertEquals("OK",response.getStatusCodeDescription());
        assertEquals("style/css",response.getValue("Content-Type"));
        assertTrue(response.getBody().contains("color:green"));
    }

   @Test
    void testHandleNotFound() {
       HttpRequest httpRequest = createHttpRequest("GET","/helo.html");

       HttpRequestHandler handler = new HttpRequestHandler();
       HttpResponse response = handler.handle(httpRequest);

        assertEquals("500",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getCreateHttpRequest());
        assertEquals("Internal Server Error",response.getStatusCodeDescription());

    }



    @Test
    void testHandlePost() {
        HttpRequest httpRequest = createHttpRequest("POST","/HelloWorld");

        HttpRequestHandler handler = new HttpRequestHandler();
        HttpResponse response = handler.handle(httpRequest);
        String body = response.getBody();
        assertEquals("200",response.getStatusCode());
        assertEquals("text/html",response.getValue("Content-Type"));
        assertTrue(body.contains("HelloWorld"));
    }

    @Test
    void testHandlePostAnother() {
        HttpRequest httpRequest = createHttpRequest("POST","/Another");

        HttpRequestHandler handler = new HttpRequestHandler();
        HttpResponse response = handler.handle(httpRequest);
        String body = response.getBody();
        assertTrue(body.contains("Another"));
        assertEquals("200",response.getStatusCode());
        assertEquals("text/html",response.getValue("Content-Type"));
    }

    private static @NonNull HttpRequest createHttpRequest(String httpMethod,String url) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setHttpMethod(httpMethod);
        httpRequest.setUrl(url);
        httpRequest.setCreateHttpRequest("HTTP/1.1");
        return httpRequest;
    }


}
