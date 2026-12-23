package webserver;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.ttw.webserver.HttpResponse;
import org.ttw.webserver.HttpResponseWriter;

public class HttpResponseWriterTest {

    @Test
    public void test200Response() {
        String body = "<html><h1>HelloWorld</h1></html>";
        HttpResponse response = createHttpResponse200();
        response.setBody(body);

        HttpResponseWriter writer = new HttpResponseWriter();
        String data = writer.writeString(response);

        String output = "HTTP/1.1 200 OK\r\n"
                + "Content-Type: text/html\r\n\r\n"
                + response.getBody();

        Assertions.assertEquals(data,output);
    }

    @Test
    public void test200WithNoBody() {
        HttpResponse response = createHttpResponse200();
        response.addHeader("Connection","Closed");
        HttpResponseWriter writer = new HttpResponseWriter();
        String data = writer.writeString(response);
        String output = "HTTP/1.1 200 OK\r\n"
                + "Content-Type: text/html\r\n"
                + "Connection: Closed\r\n\r\n";
        Assertions.assertEquals(data,output);
    }

    @Test
    public void tes400Request() {
        String body = "<html><h1>Bad Request</h1></html>";
        HttpResponse response = createHttpResponse200();
        response.setStatusCode("400");
        response.setBody(body);
        HttpResponseWriter writer = new HttpResponseWriter();
        String data = writer.writeString(response);
        String output = "HTTP/1.1 400 Bad Request\r\n"
                + "Content-Type: text/html\r\n"
                + "\r\n"
                + "<html><h1>Bad Request</h1></html>";
        System.out.println(data + output);
        Assertions.assertEquals(data,output);
    }

    public HttpResponse createHttpResponse200(){
        HttpResponse response = new HttpResponse();
        response.setHttpVersion("HTTP/1.1");
        response.setStatusCode("200");
        response.addHeader("Content-Type","text/html");
        return response;
    }

}
