package org.ttw.webserver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;


public class HttpRequestHandler {

    public static final String OK = "200";
    public static final String NOT_FOUND = "404";
    public static final String INTERNAL_SERVER_ERROR = "500";
    public static final String CONTENT_TYPE = "Content-Type";




    public static final String serverRoot = "./";
    public static final String GET_METHOD = "GET";
    public static final String POST_METHOD = "POST";

    private HashMap<String,String> contentType = new HashMap<>();

    public HttpRequestHandler() {
        this.contentType.put("html", "text/html");
        this.contentType.put("htm", "text/html");
        this.contentType.put("css", "style/css");
        this.contentType.put("", "style/css");
    }


    public HttpResponse handle(HttpRequest httpRequest){
        HttpResponse httpResponse = new HttpResponse();
        if (httpRequest.getHttpMethod().equals(GET_METHOD)){
            handleGet(httpRequest, httpResponse);
        }else if(httpRequest.getHttpMethod().equals(POST_METHOD)){
            handlePost(httpRequest,httpResponse);
        }
        return httpResponse;
    }

    void handleGet(HttpRequest httpRequest,HttpResponse httpResponse) {
        String url = httpRequest.getUrl();
        Path path = resolvePath(url);
        try {
            httpResponse.setStatusCode(OK);
                httpResponse.setCreateHttpRequest("HTTP/1.1");
                resolveContent(httpResponse, path);
                resolveContentType(httpResponse, path);

        } catch (IOException e) {
                e.printStackTrace();
                try {
                    resolveContent(httpResponse, Path.of(serverRoot + "notfound.html"));
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                httpResponse.setStatusCode(INTERNAL_SERVER_ERROR);
            }

    }

    public void handlePost(HttpRequest httpRequest, HttpResponse httpResponse) {

        String prefix = "org.ttw.webserver.";
        String action = prefix + httpRequest.getUrl().replace("/","");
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

    private void resolveContentType(HttpResponse httpResponse, Path path) {
        String extension = getExtension(path);
        String contentType = this.contentType.get(extension);
        httpResponse.addHeader("Content-Type",contentType);
    }

    private static String resolveContent(HttpResponse httpResponse, Path path) throws IOException {
        String content = Files.readString(path);
        httpResponse.setBody(content);
        httpResponse.addHeader("Content-Length",String.valueOf(content.length()));

        return content;
    }

    private static Path resolvePath(String url) {
        Path path;
        if ("/".equals(url)){
            path = Path.of("index.html");
        }else {
            path = Path.of(serverRoot + url.substring(1));
        }
        return path;
    }

    public String getExtension(Path path) {
        if (path == null) {
            return "";
        }

        String fileName = path.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0) {
            return fileName.substring(dotIndex + 1);
        }
        return "";
    }

}
