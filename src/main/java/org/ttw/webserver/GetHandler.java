package org.ttw.webserver;

import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

@Getter
@Setter
public class GetHandler implements RequestHandler{
    String httpMethod;

    public static final String OK = "200";
    public static final String NOT_FOUND = "404";
    public static final String INTERNAL_SERVER_ERROR = "500";
    public static final String CONTENT_TYPE = "Content-Type";

    public static final String serverRoot = ".";
    public static final String GET_METHOD = "GET";
    public static final String POST_METHOD = "POST";
    public static final String CONTENT_LENGTH = "Content-Length";

    private HashMap<String,String> contentType = new HashMap<>();

    public GetHandler() {
            this.contentType.put("html", "text/html");
            this.contentType.put("htm", "text/html");
            this.contentType.put("css", "style/css");
            this.contentType.put("", "style/css");
        }

    @Override
    public void handle(HttpRequest request,HttpResponse response) {
        String url = request.getUrl();
        Path path = resolvePath(url);
        try {
            response.setStatusCode(OK);
            response.setHttpVersion("HTTP/1.1");
            resolveContent(response, path);
            resolveContentType(response, path);
        } catch (IOException e) {
            e.printStackTrace();
            try {
                resolveContent(response, Path.of(serverRoot + "/notfound.html"));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            response.setStatusCode(INTERNAL_SERVER_ERROR);
        }

    }

    private void resolveContentType(HttpResponse httpResponse, Path path) {
        String extension = getExtension(path);
        String contentType = this.contentType.get(extension);
        httpResponse.addHeader(CONTENT_TYPE,contentType);
    }

    private static String resolveContent(HttpResponse httpResponse, Path path) throws IOException {
        String content = Files.readString(path);
        httpResponse.setBody(content);
        httpResponse.addHeader(CONTENT_LENGTH,String.valueOf(content.length()));

        return content;
    }

    private static Path resolvePath(String url) {
        Path path;
        if ("/".equals(url)){
            path = Path.of( serverRoot+ "/index.html");
        }else {
            path = Path.of(serverRoot + url);
        }
        return path;
    }

    public String getExtension(Path path) {
        if (path == null) {
            return "";
        }
        System.out.println(path.getFileName() + "get extension");

        String fileName = path.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0) {
            return fileName.substring(dotIndex + 1);
        }
        return "";
    }

}
