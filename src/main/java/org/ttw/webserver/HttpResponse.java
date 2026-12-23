package org.ttw.webserver;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;

@Getter
@Setter
public class HttpResponse  extends HttpMessage{
    HashMap<String ,String> statusCodeMapping = new HashMap<>();
    String statusCode;
    String statusCodeDescription;

    public HttpResponse() {
        statusCodeMapping.put("200","OK");
        statusCodeMapping.put("201","Created");
        statusCodeMapping.put("400","Bad Request");
        statusCodeMapping.put("404","Not Found");
        statusCodeMapping.put("500","Internal Server Error");
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode){
        this.statusCode = statusCode;
        this.setStatusCodeDescription(this.statusCodeMapping.get(statusCode));
    }

}
