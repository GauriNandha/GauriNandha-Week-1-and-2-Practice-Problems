import java.util.*;

class Event {
    String url;
    String userId;
    String source;

    Event(String url, String userId, String source) {
        this.url = url;
        this.userId = userId;
        this.source = source;
    }
}

public class AnalyticsDashboard {
    private HashMap<String, Integer> pageViews = new HashMap<>();
    private HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();
    private HashMap<String, Integer> trafficSources = new HashMap<>();
    public void processEvent(Event event) {
        pageViews.put(event.url,
                pageViews.getOrDefault(event.url, 0) + 1);
        uniqueVisitors.putIfAbsent(event.url, new HashSet<>());
        uniqueVisitors.get(event.url).add(event.userId);
        trafficSources.put(event.source,
                trafficSources.getOrDefault(event.source, 0) + 1);
    }
    public void getDashboard() {

        System.out.println("\n===== REAL-TIME DASHBOARD =====\n");
        PriorityQueue<Map.Entry<String, Integer>> pq =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        pq.addAll(pageViews.entrySet());

        System.out.println("Top Pages:");

        int rank = 1;

        while (!pq.isEmpty() && rank <= 10) {

            Map.Entry<String, Integer> entry = pq.poll();
            String page = entry.getKey();
            int views = entry.getValue();
            int unique = uniqueVisitors.get(page).size();

            System.out.println(rank + ". " + page +
                    " - " + views + " views (" + unique + " unique)");

            rank++;
        }
        int total = 0;
        for (int count : trafficSources.values())
            total += count;

        System.out.println("\nTraffic Sources:");

        for (String source : trafficSources.keySet()) {

            int count = trafficSources.get(source);
            double percent = (count * 100.0) / total;

            System.out.printf("%s: %.2f%%\n", source, percent);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AnalyticsDashboard dashboard = new AnalyticsDashboard();

        System.out.print("Enter number of page view events: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.print("\nEnter Page URL: ");
            String url = sc.nextLine();

            System.out.print("Enter User ID: ");
            String user = sc.nextLine();

            System.out.print("Enter Traffic Source: ");
            String source = sc.nextLine();

            dashboard.processEvent(new Event(url, user, source));
        }

        dashboard.getDashboard();

        sc.close();
    }
}