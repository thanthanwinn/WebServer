package org.ttw.webserver;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;

@Getter
@Setter
public class HttpRequest extends HttpMessage {
    String httpMethod;
    String url;
}
