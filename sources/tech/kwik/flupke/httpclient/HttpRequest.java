package tech.kwik.flupke.httpclient;

import j$.util.concurrent.Flow$Publisher;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
public class HttpRequest {
    private final HttpHeaders headers;
    private final String method;
    private Optional timeout;
    private final URI uri;

    public interface BodyPublisher extends Flow$Publisher {
    }

    public static Builder newBuilder(URI uri) {
        return new Builder().uri(uri);
    }

    private HttpRequest(String str, URI uri, Map map, BodyPublisher bodyPublisher, Optional optional) {
        this.method = str;
        this.uri = uri;
        this.headers = new HttpHeaders(map);
        this.timeout = optional;
    }

    public URI uri() {
        return this.uri;
    }

    public HttpHeaders headers() {
        return new HttpHeaders();
    }

    public static class Builder {
        private URI uri;
        private String method = "GET";
        private Map headers = new HashMap();
        private Optional timeout = Optional.empty();

        public HttpRequest build() {
            return new HttpRequest(this.method, this.uri, this.headers, null, this.timeout);
        }

        public Builder uri(URI uri) {
            this.uri = uri;
            return this;
        }
    }
}
