package org.ttw.webserver;

import java.beans.Transient;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;


public class HttpRequestHandler {

    public static final String serverRoot = "./";

    private HashMap<String,String> contentType = new HashMap<>();

    public HttpRequestHandler() {
        this.contentType.put("html", "text/html");
        this.contentType.put("htm", "text/html");
        this.contentType.put("css", "style/css");
        this.contentType.put("", "style/css");
    }


    public HttpResponse handle(HttpRequest httpRequest){
        HttpResponse httpResponse = new HttpResponse();
        if (httpRequest.getHttpMethod().equals("GET")){
            handleGet(httpRequest, httpResponse);
        }else if(httpRequest.getHttpMethod().equals("POST")){
           // handlePost(httpRequest);
        }
        return httpResponse;
    }

    void handleGet(HttpRequest httpRequest,HttpResponse httpResponse) {
        String url = httpRequest.getUrl();
        String path;
            try {
                httpResponse.setStatusCode("200");
                httpResponse.setHttpVersion("HTTP/1.1");
                String[] extension = url.split("\\.");
                String contentType = this.contentType.get(extension[1]);
                path = serverRoot+url.substring(1);
                String content = Files.readString(Path.of(path));
                System.out.println(content + "content");
                httpResponse.addHeader("Content-Type",contentType);
                httpResponse.setBody(content);

            } catch (IOException e) {
                e.printStackTrace();
                try {
                    String content = Files.readString(Path.of(serverRoot+ "notfound.html"));
                    httpResponse.setBody(content);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                httpResponse.setStatusCode("404");
                httpResponse.addHeader("Content-Type","text/html");
            }

    }

}
