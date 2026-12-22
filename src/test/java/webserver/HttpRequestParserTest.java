package webserver;


import org.junit.jupiter.api.Test;
import org.ttw.webserver.HttpRequestParser;
import org.ttw.webserver.HttpRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HttpRequestParserTest {

     @Test
    void testStatusLineParse() {
        HttpRequestParser parser = new HttpRequestParser();
        String stringHttpRequest = "GET / HTTP/1.1\r\n";

        HttpRequest httpRequest = parser.parse(stringHttpRequest);
        assertEquals("GET", httpRequest.getHttpMethod());
        assertEquals("/", httpRequest.getUrl());
        assertEquals("HTTP/1.1", httpRequest.getCreateHttpRequest());
    }

    @Test
    void testPostMethodStatusLineParse() {
        HttpRequestParser parser = new HttpRequestParser();
        String stringHttpRequest = "POST /hello HTTP/1.1\r\n";

        HttpRequest httpRequest = parser.parse(stringHttpRequest);
        assertEquals("POST", httpRequest.getHttpMethod());
        assertEquals("/hello", httpRequest.getUrl());
        assertEquals("HTTP/1.1", httpRequest.getCreateHttpRequest());
    }

    @Test
    void testPostMethodStatusLineParseWithHeaders() {
        HttpRequestParser parser = new HttpRequestParser();
        String stringHttpRequest = "POST /hello HTTP/1.1\r\n"
                +"Content-Type: application/json\r\n"
                +"\r\n"
                +"Hello World";


        HttpRequest httpRequest = parser.parse(stringHttpRequest);
        assertEquals("POST", httpRequest.getHttpMethod());
        assertEquals("/hello", httpRequest.getUrl());
        assertEquals("HTTP/1.1", httpRequest.getCreateHttpRequest());
        assertEquals("application/json", httpRequest.getValue("Content-Type"));
        assertEquals("Hello World", httpRequest.getBody());
    }

}
