package com.ganakix;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The Ganakix API client: one method per route (see {@link Operations}),
 * for Java 11+ and Kotlin. The call behind every method puts the key in the
 * Authorization header, sends and reads JSON, and throws
 * {@link GanakixException} for any reply that is not a success. No retry,
 * no cache, no library.
 *
 * <pre>{@code
 * GanakixClient ganakix = new GanakixClient(System.getenv("GANAKIX_API_KEY"));
 * Map<String, Object> reply = ganakix.panchanga(Map.of("datetime_utc", "...", "latitude", 0, "longitude", 0));
 * }</pre>
 */
public class GanakixClient extends Operations {
    public static final String DEFAULT_BASE_URL = "https://api.ganakix.com/v1";
    public static final String VERSION = "0.1.1";
    private static final Pattern PATH_PARAM = Pattern.compile("\\{(\\w+)\\}");

    private final String apiKey;
    private final String baseUrl;
    private final Transport transport;

    public GanakixClient(String apiKey) {
        this(apiKey, DEFAULT_BASE_URL, null);
    }

    public GanakixClient(String apiKey, String baseUrl, Transport transport) {
        if (apiKey == null || apiKey.isEmpty()) throw new IllegalArgumentException("apiKey is required");
        this.apiKey = apiKey;
        this.baseUrl = baseUrl == null ? DEFAULT_BASE_URL : baseUrl;
        this.transport = transport == null ? defaultTransport(Duration.ofSeconds(30)) : transport;
    }

    /** Never shows the key. */
    @Override
    public String toString() {
        return "GanakixClient(" + baseUrl + ")";
    }

    private static String encode(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8).replace("+", "%20");
    }

    public static String buildUrl(String baseUrl, String path, Map<String, String> pathParams, Map<String, Object> query) {
        Matcher m = PATH_PARAM.matcher(path);
        StringBuilder filled = new StringBuilder();
        while (m.find()) {
            String v = pathParams == null ? null : pathParams.get(m.group(1));
            if (v == null || v.isEmpty()) throw new IllegalArgumentException("missing path parameter " + m.group(1));
            m.appendReplacement(filled, Matcher.quoteReplacement(encode(v)));
        }
        m.appendTail(filled);
        List<String> pairs = new ArrayList<>();
        if (query != null) {
            for (Map.Entry<String, Object> e : query.entrySet()) {
                if (e.getValue() != null) pairs.add(encode(e.getKey()) + "=" + encode(String.valueOf(e.getValue())));
            }
        }
        return baseUrl.replaceAll("/+$", "") + filled + (pairs.isEmpty() ? "" : "?" + String.join("&", pairs));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected Map<String, Object> call(String method, String path, Map<String, String> pathParams, Map<String, Object> query,
            Object body, String requestId) {
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("authorization", "Bearer " + apiKey);
        headers.put("accept", "application/json");
        headers.put("user-agent", "ganakix-java/" + VERSION);
        String json = null;
        if (body != null) {
            headers.put("content-type", "application/json");
            json = Json.write(body);
        }
        if (requestId != null && !requestId.isEmpty()) headers.put("x-request-id", requestId);
        Transport.Reply reply = transport.send(method, buildUrl(baseUrl, path, pathParams, query), headers, json);
        Object parsed = null;
        if (reply.body != null && !reply.body.isEmpty()) {
            try {
                parsed = Json.parse(reply.body);
            } catch (IllegalArgumentException e) {
                parsed = reply.body;
            }
        }
        if (reply.status < 200 || reply.status > 299) {
            String rid = null;
            for (Map.Entry<String, String> h : reply.headers.entrySet()) {
                if (h.getKey().toLowerCase(Locale.ROOT).equals("x-request-id")) rid = h.getValue();
            }
            throw new GanakixException(reply.status, parsed, rid);
        }
        return parsed instanceof Map ? (Map<String, Object>) parsed : new LinkedHashMap<>();
    }

    /** The default transport: java.net.http, with this timeout. */
    public static Transport defaultTransport(Duration timeout) {
        HttpClient http = HttpClient.newBuilder().connectTimeout(timeout).build();
        return (method, url, headers, body) -> {
            HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(url)).timeout(timeout)
                    .method(method, body == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(body));
            for (Map.Entry<String, String> h : headers.entrySet()) b.header(h.getKey(), h.getValue());
            try {
                HttpResponse<String> res = http.send(b.build(), HttpResponse.BodyHandlers.ofString());
                Map<String, String> out = new LinkedHashMap<>();
                res.headers().map().forEach((k, v) -> out.put(k.toLowerCase(Locale.ROOT), String.join(",", v)));
                return new Transport.Reply(res.statusCode(), out, res.body());
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("interrupted", e);
            }
        };
    }
}
