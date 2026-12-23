package org.ttw.webserver;

public class HttpResponseWriter {

    public String writeString(HttpResponse response) {
        StringBuilder buffer = new StringBuilder();
        buffer.append(response.getHttpVersion()).append(" ")
                .append(response.getStatusCode()).append(" ")
                .append(response.getStatusCodeDescription()).append("\r\n");
        for( String header: response.getHeaders().keySet()){
            buffer.append(header).append(": ").append(response.headers.get(header)).append("\r\n");
        }
        buffer.append("\r\n");
        if (response.getBody() != null){
            buffer.append(response.getBody());
        }
        return  buffer.toString();

    }
}
