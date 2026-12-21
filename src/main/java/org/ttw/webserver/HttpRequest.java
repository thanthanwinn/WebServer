package org.ttw.webserver;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;

@Getter
@Setter
public class HttpRequest {
    String httpMethod;
    String url;
    String httpVersion;
    HashMap<String,String> headers = new HashMap<>();
    String body;
    public void addHeader(String type,String value){
        this.headers.put(type,value);
    }
    public String getValue(String type) {
        var data =  headers.get(type);
        return data;
    }
}
