package com.ganakix;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The client against a mock transport: no network, no key, no test library. Run its main. */
public final class ClientTest {
    private static final String KEY = "test-key-not-real";
    private static int failures = 0;

    private static void check(boolean ok, String what) {
        if (!ok) {
            failures++;
            System.out.println("FAIL: " + what);
        }
    }

    private static final class Seen {
        final String method, url, body;
        final Map<String, String> headers;

        Seen(String method, String url, Map<String, String> headers, String body) {
            this.method = method;
            this.url = url;
            this.headers = headers;
            this.body = body;
        }
    }

    private static Transport mock(int status, String reply, List<Seen> seen) {
        return (method, url, headers, body) -> {
            seen.add(new Seen(method, url, headers, body));
            return new Transport.Reply(status, Map.of("X-Request-Id", "req-1"), reply);
        };
    }

    public static void main(String[] args) {
        List<Seen> seen = new ArrayList<>();
        GanakixClient c = new GanakixClient(KEY, "https://mock.invalid/v1/",
                mock(200, "{\"success\":true,\"version\":\"1\",\"request_id\":\"r\",\"timestamp\":\"t\",\"data\":{\"tithi\":\"made-up\",\"n\":[1,2.5,-3e2]}}", seen));
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("datetime_utc", "2000-01-01T00:00:00Z");
        Map<String, Object> reply = c.panchanga(body, "abc");
        check(Boolean.TRUE.equals(reply.get("success")), "envelope");
        check(((Map<?, ?>) reply.get("data")).get("n").toString().equals("[1, 2.5, -300.0]"), "numbers " + ((Map<?, ?>) reply.get("data")).get("n"));
        Seen s = seen.get(0);
        check(s.url.equals("https://mock.invalid/v1/panchanga"), "url " + s.url);
        check(s.method.equals("POST"), "method");
        check(s.headers.get("authorization").equals("Bearer " + KEY), "auth");
        check("abc".equals(s.headers.get("x-request-id")), "request id");
        check("{\"datetime_utc\":\"2000-01-01T00:00:00Z\"}".equals(s.body), "body " + s.body);

        seen.clear();
        c = new GanakixClient(KEY, "https://mock.invalid/v1", mock(200, "{\"success\":true}", seen));
        c.tarotCardsCardId("major 00/fool", null, null);
        c.locationSearch("made-up town", 3, null, null);
        check(seen.get(0).url.equals("https://mock.invalid/v1/tarot/cards/major%2000%2Ffool"), "path " + seen.get(0).url);
        check(seen.get(0).body == null, "no body on GET");
        check(seen.get(1).url.equals("https://mock.invalid/v1/location/search?q=made-up%20town&limit=3"), "query " + seen.get(1).url);

        seen.clear();
        c = new GanakixClient(KEY, null, mock(422, "{\"error\":{\"code\":\"INVALID_DATE\",\"message\":\"bad date\"}}", seen));
        try {
            c.birthChart(new LinkedHashMap<>());
            check(false, "should throw");
        } catch (GanakixException e) {
            check(e.getStatus() == 422 && "INVALID_DATE".equals(e.getCode()) && "req-1".equals(e.getRequestId()), "error fields");
            check(!e.getMessage().contains(KEY) && !c.toString().contains(KEY), "key never shown");
        }
        check(seen.get(0).url.startsWith("https://api.ganakix.com/v1/birth-chart"), "default base");
        check("{}".equals(seen.get(0).body), "empty body");
        try {
            new GanakixClient("");
            check(false, "empty key accepted");
        } catch (IllegalArgumentException expected) {
            // good
        }
        System.out.println(failures == 0 ? "client_test: all checks passed" : "client_test: " + failures + " failed");
        if (failures != 0) System.exit(1);
    }
}
