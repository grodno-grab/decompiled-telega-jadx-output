package ru.ok.android.commons.http;

import android.net.TrafficStats;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import ru.ok.android.commons.http.HttpResponse;

/* JADX INFO: loaded from: classes5.dex */
public class TcpHttpClient implements HttpClient {
    private int connectTimeout;
    private int readTimeout;
    private int socketTag = -1;

    public static int getResponseCode(HttpURLConnection httpURLConnection) throws IOException {
        try {
            return httpURLConnection.getResponseCode();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new IOException(e);
        }
    }

    @Override // ru.ok.android.commons.http.HttpClient
    public HttpResponse execute(HttpRequest httpRequest) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(httpRequest.getUrl()).openConnection();
        for (HttpHeader httpHeader : httpRequest.getHeaders()) {
            httpURLConnection.setRequestProperty(httpHeader.getName(), httpHeader.getValue());
        }
        HttpRequestBody body = httpRequest.getBody();
        try {
            httpURLConnection.setRequestMethod(httpRequest.getMethod());
            if (body != null) {
                httpURLConnection.setDoOutput(true);
                if (body.getContentLength() >= 0) {
                    httpURLConnection.setFixedLengthStreamingMode(body.getContentLength());
                } else {
                    httpURLConnection.setChunkedStreamingMode(0);
                }
            }
            connect(httpURLConnection, this.socketTag, this.connectTimeout, this.readTimeout);
            if (body != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                try {
                    body.writeTo(bufferedOutputStream);
                    bufferedOutputStream.close();
                } catch (Throwable th) {
                    bufferedOutputStream.close();
                    throw th;
                }
            }
            HttpResponse.Builder builder = HttpResponse.builder();
            builder.statusCode(getResponseCode(httpURLConnection));
            for (String str : httpURLConnection.getHeaderFields().keySet()) {
                if (str != null) {
                    builder.header(str, httpURLConnection.getHeaderField(str));
                }
            }
            builder.body(new HttpResponseBodyAdapter(httpURLConnection));
            return builder.build();
        } catch (IOException e) {
            httpURLConnection.disconnect();
            throw e;
        }
    }

    private static void connect(HttpURLConnection httpURLConnection, int i, int i2, int i3) {
        int threadStatsTag;
        if (i != -1) {
            threadStatsTag = TrafficStats.getThreadStatsTag();
            TrafficStats.setThreadStatsTag(i);
        } else {
            threadStatsTag = -1;
        }
        try {
            if (i2 > 0) {
                try {
                    try {
                        try {
                            httpURLConnection.setConnectTimeout(i2);
                        } catch (SecurityException e) {
                            Throwable cause = e.getCause();
                            if (cause == null) {
                                throw e;
                            }
                            String name = cause.getClass().getName();
                            if (!name.equals("libcore.io.GaiException") && !name.equals("android.system.GaiException")) {
                                throw e;
                            }
                            throw new UnknownHostException();
                        }
                    } catch (NullPointerException e2) {
                        throw e2;
                    }
                } catch (IllegalArgumentException e3) {
                    throw e3;
                }
            }
            if (i3 > 0) {
                httpURLConnection.setReadTimeout(i3);
            }
            httpURLConnection.connect();
            if (threadStatsTag != -1) {
                TrafficStats.setThreadStatsTag(threadStatsTag);
            }
        } catch (Throwable th) {
            if (threadStatsTag != -1) {
                TrafficStats.setThreadStatsTag(threadStatsTag);
            }
            throw th;
        }
    }

    private static class HttpResponseBodyAdapter implements HttpResponseBody {
        private final HttpURLConnection conn;

        HttpResponseBodyAdapter(HttpURLConnection httpURLConnection) {
            this.conn = httpURLConnection;
        }

        @Override // ru.ok.android.commons.http.HttpResponseBody
        public InputStream getStream() {
            return new BufferedInputStream(this.conn.getInputStream());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.conn.disconnect();
        }
    }
}
