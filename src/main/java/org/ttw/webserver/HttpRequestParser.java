package org.ttw.webserver;

public class HttpRequestParser {
    public static final String HEADER_KEY_VALUE_SEPARATOR = ": ";

    public HttpRequest parse(String httpRequest){
        String[] lines = httpRequest.split("\r\n");
        HttpRequest httpServerRequest = new HttpRequest();

        setHttpStatusLines(lines, httpServerRequest);
        parserHeaders(lines, httpServerRequest);

        return httpServerRequest;
    }

    private static void parserHeaders(String[] lines, HttpRequest httpRequest) {
        int i ;
        for (i = 1; i < lines.length; i++){
            var line = lines[i];
            if (line.isEmpty()){
                i++;
                break;
            }
            String[] header = line.split("\r\n");
            String[] keyValue = header[0].split(HEADER_KEY_VALUE_SEPARATOR);

            var key = keyValue[0];
            var value = keyValue[1];
            httpRequest.addHeader(key,value);
        }
        if (i < lines.length){
            String body = lines[i];
            httpRequest.setBody(body);
        }
    }

    private static HttpRequest setHttpStatusLines(String[] lines, HttpRequest httpRequest) {
        String[] status = lines[0].split(" ");
        String httpMethod = status[0];
        String httpUrl = status[1];
        String httpVersion = status[2];
        httpRequest.setUrl(httpUrl);
        httpRequest.setCreateHttpRequest(httpVersion);
        httpRequest.setHttpMethod(httpMethod);
        return httpRequest;
    }
}
