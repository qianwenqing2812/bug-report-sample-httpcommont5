package com.example;

import org.apache.http.client.config.RequestConfig;

public final class HttpClientUtils {

    private static final int SOCKET_TIMEOUT = 10000;

    private static final int CONNECT_TIMEOUT = 10000;

    private static RequestConfig.Builder newRequestConfigBuilder() {
        return RequestConfig
                .custom()
                .setSocketTimeout(SOCKET_TIMEOUT)
                .setConnectTimeout(CONNECT_TIMEOUT);
    }
}
