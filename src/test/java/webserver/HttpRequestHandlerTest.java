package webserver;

import org.junit.jupiter.api.Test;
import org.ttw.webserver.HttpRequest;
import org.ttw.webserver.HttpRequestHandler;
import org.ttw.webserver.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HttpRequestHandlerTest {
    @Test
    public void testHandleRequest() {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setHttpMethod("GET");
        httpRequest.setUrl("/");
        httpRequest.setHttpVersion("HTTP/1.1");

        HttpRequestHandler handler = new HttpRequestHandler();
        HttpResponse response = handler.handle(httpRequest);

        assertEquals("200",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getHttpVersion());
        assertEquals("OK",response.getStatusCodeDescription());
        assertEquals("text/html",response.getValue("Content-Type"));
        assertTrue(response.getBody().contains("HelloWorld"));
    }

    @Test
    void testHandleCSS() {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setHttpMethod("GET");
        httpRequest.setUrl("/style.css");
        httpRequest.setHttpVersion("HTTP/1.1");

        HttpRequestHandler handler = new HttpRequestHandler();
        HttpResponse response = handler.handle(httpRequest);

        assertEquals("200",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getHttpVersion());
        assertEquals("OK",response.getStatusCodeDescription());
        assertEquals("style/css",response.getValue("Content-Type"));
        assertTrue(response.getBody().contains("color:green"));
    }

    @Test
    void testHandleNotFound() {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setHttpMethod("GET");
        httpRequest.setUrl("/helo.html");
        httpRequest.setHttpVersion("HTTP/1.1");

        HttpRequestHandler handler = new HttpRequestHandler();
        HttpResponse response = handler.handle(httpRequest);

        assertEquals("404",response.getStatusCode());
        assertEquals("HTTP/1.1",response.getHttpVersion());
        assertEquals("Not Found",response.getStatusCodeDescription());
        assertEquals("text/html",response.getValue("Content-Type"));
        assertTrue(response.getBody().contains("Not Found"));
    }
}
