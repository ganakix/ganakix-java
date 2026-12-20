package com.ganakix;

import java.util.Map;

/** A reply that is not a success: the HTTP status, and the API's error code and message when it sent them. */
public final class GanakixException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final int status;
    private final String code;
    private final String requestId;
    private final transient Object body;

    public GanakixException(int status, Object body, String requestId) {
        super(describe(status, body));
        this.status = status;
        this.code = field(body, "code");
        this.requestId = requestId;
        this.body = body;
    }

    public int getStatus() { return status; }
    public String getCode() { return code; }
    public String getRequestId() { return requestId; }
    public Object getBody() { return body; }

    private static String field(Object body, String name) {
        if (body instanceof Map && ((Map<?, ?>) body).get("error") instanceof Map) {
            Object v = ((Map<?, ?>) ((Map<?, ?>) body).get("error")).get(name);
            return v instanceof String ? (String) v : null;
        }
        return null;
    }

    private static String describe(int status, Object body) {
        String code = field(body, "code");
        String message = field(body, "message");
        return status + (code == null ? "" : " " + code) + (message == null ? "" : ": " + message);
    }
}
