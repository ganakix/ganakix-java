import com.ganakix.GanakixClient;
import com.ganakix.GanakixException;
import java.util.Map;

/**
 * Live smoke test: one /birth-chart call. Needs GANAKIX_API_KEY;
 * GANAKIX_BASE_URL is optional. Never prints the key.
 *
 * <pre>
 * javac -d out src/main/java/com/ganakix/*.java smoke/Smoke.java
 * java -cp out Smoke
 * </pre>
 */
public final class Smoke {
    private Smoke() {
    }

    public static void main(String[] args) {
        System.exit(run());
    }

    static int run() {
        String key = System.getenv("GANAKIX_API_KEY");
        if (key == null || key.isEmpty()) {
            System.err.println("Set GANAKIX_API_KEY (and GANAKIX_BASE_URL for another server).");
            return 2;
        }
        String base = System.getenv("GANAKIX_BASE_URL");
        GanakixClient ganakix = new GanakixClient(key, base == null || base.isEmpty() ? null : base, null);
        // A made-up chart, not a real person's birth details.
        Map<String, Object> chart = Map.of(
            "datetime_utc", "1992-08-14T09:30:00Z",
            "latitude", 40.7128,
            "longitude", -74.006,
            "timezone", "America/New_York");
        try {
            Map<String, Object> reply = ganakix.birthChart(chart);
            Object data = reply.get("data");
            if (!Boolean.TRUE.equals(reply.get("success")) || data == null) {
                System.out.println("failed: the reply has no data");
                return 1;
            }
            int fields = data instanceof Map ? ((Map<?, ?>) data).size() : 0;
            System.out.println("ok: request_id=" + reply.get("request_id") + " version=" + reply.get("version")
                + " data fields=" + fields);
            return 0;
        } catch (GanakixException e) {
            System.out.println("failed: status=" + e.getStatus() + " code=" + e.getCode()
                + " request_id=" + e.getRequestId());
            return 1;
        } catch (RuntimeException e) {
            System.out.println("failed: " + e);
            return 1;
        }
    }
}
