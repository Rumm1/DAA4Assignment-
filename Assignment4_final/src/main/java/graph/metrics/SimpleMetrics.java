package graph.metrics;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
public class SimpleMetrics {
    private final Map<String, Long> counters = new ConcurrentHashMap<>();
    private final Map<String, Long> startTimes = new ConcurrentHashMap<>();
    private final Map<String, Long> elapsed = new ConcurrentHashMap<>();
    public void add(String name, long delta) { counters.merge(name, delta, Long::sum); }
    public long get(String name) { return counters.getOrDefault(name, 0L); }
    public void start(String name) { startTimes.put(name, System.nanoTime()); }
    public void stop(String name) { Long s = startTimes.remove(name); if (s != null) { long e = System.nanoTime() - s; elapsed.merge(name, e, Long::sum); } }
    public long elapsed(String name) { return elapsed.getOrDefault(name, 0L); }
}
