package webserver;

import org.junit.jupiter.api.Test;
import org.ttw.webserver.HttpResponse;
import org.ttw.webserver.HttpResponseWriter;

import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

        assertEquals(data,output);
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
        assertEquals(data,output);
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
        assertEquals(data,output);
    }

    public HttpResponse createHttpResponse200(){
        HttpResponse response = new HttpResponse();
        response.setHttpVersion("HTTP/1.1");
        response.setStatusCode("200");
        response.addHeader("Content-Type","text/html");
        return response;
    }

    public void writeBufferOutput(String message,ByteArrayOutputStream byteArrayOutputStream) {
        BufferedOutputStream bOut = new BufferedOutputStream(byteArrayOutputStream);
        try {
            bOut.write(message.getBytes());
            bOut.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        assertEquals(message , byteArrayOutputStream.toString());
    }

    @Test
    public void test200ResponseToSocket() {
        String body = "<html><h1>HelloWorld</h1></html>";
        HttpResponse response = createHttpResponse200();
        response.setBody(body);

        HttpResponseWriter writer = new HttpResponseWriter();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String responseString = writer.writeString(response);
         writeBufferOutput(responseString, byteArrayOutputStream);

        String output = "HTTP/1.1 200 OK\r\n"
                + "Content-Type: text/html\r\n\r\n"
                + response.getBody();

        assertEquals(byteArrayOutputStream.toString(),output);
    }


}
