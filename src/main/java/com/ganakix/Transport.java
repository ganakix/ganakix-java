package com.ganakix;

import java.util.Map;

/** Sends one request. Replace the default (java.net.http) for tests or another HTTP library. */
@FunctionalInterface
public interface Transport {
    /** What came back: the status, the headers (lower-case names) and the body text. */
    final class Reply {
        public final int status;
        public final Map<String, String> headers;
        public final String body;

        public Reply(int status, Map<String, String> headers, String body) {
            this.status = status;
            this.headers = headers;
            this.body = body;
        }
    }

    Reply send(String method, String url, Map<String, String> headers, String body);
}
