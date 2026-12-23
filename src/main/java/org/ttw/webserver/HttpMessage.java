package org.ttw.webserver;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.LinkedHashMap;

@Getter
@Setter
public class HttpMessage {
    String httpVersion;
    HashMap<String,String> headers = new LinkedHashMap<>();
    String body;
    public void addHeader(String type,String value){
        this.headers.put(type,value);
    }
    public String getValue(String type) {
        var data =  headers.get(type);
        return data;
    }
}
