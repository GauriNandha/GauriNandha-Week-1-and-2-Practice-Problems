import java.util.*;

class Video {
    String id;
    String data;

    Video(String id, String data) {
        this.id = id;
        this.data = data;
    }
}

public class MultiLevelCache {

    // L1 Cache (10,000 items)
    LinkedHashMap<String, Video> L1;

    // L2 Cache (100,000 items)
    LinkedHashMap<String, Video> L2;

    // L3 Database
    HashMap<String, Video> L3 = new HashMap<>();

    int L1_CAP = 10000;
    int L2_CAP = 100000;

    int L1_hits = 0;
    int L2_hits = 0;
    int L3_hits = 0;

    public MultiLevelCache() {

        L1 = new LinkedHashMap<String, Video>(L1_CAP, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, Video> e) {
                return size() > L1_CAP;
            }
        };

        L2 = new LinkedHashMap<String, Video>(L2_CAP, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, Video> e) {
                return size() > L2_CAP;
            }
        };
    }

    // Add videos to database
    public void addVideo(Video v) {
        L3.put(v.id, v);
    }

    // Get video
    public Video getVideo(String id) {

        // Check L1
        if (L1.containsKey(id)) {
            L1_hits++;
            System.out.println("L1 Cache HIT (0.5ms)");
            return L1.get(id);
        }

        System.out.println("L1 Cache MISS");

        // Check L2
        if (L2.containsKey(id)) {

            L2_hits++;
            System.out.println("L2 Cache HIT (5ms)");

            Video v = L2.get(id);

            // Promote to L1
            L1.put(id, v);

            System.out.println("Promoted to L1");

            return v;
        }

        System.out.println("L2 Cache MISS");

        // Check L3 (Database)
        if (L3.containsKey(id)) {

            L3_hits++;
            System.out.println("L3 Database HIT (150ms)");

            Video v = L3.get(id);

            // Add to L2
            L2.put(id, v);

            System.out.println("Added to L2");

            return v;
        }

        System.out.println("Video not found");
        return null;
    }

    // Show statistics
    public void getStatistics() {

        int total = L1_hits + L2_hits + L3_hits;

        if (total == 0) total = 1;

        System.out.println("\nCache Statistics");

        System.out.println("L1 Hit Rate: " +
                (L1_hits * 100.0 / total) + "%");

        System.out.println("L2 Hit Rate: " +
                (L2_hits * 100.0 / total) + "%");

        System.out.println("L3 Hit Rate: " +
                (L3_hits * 100.0 / total) + "%");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MultiLevelCache cache = new MultiLevelCache();

        System.out.print("Enter number of videos in database: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.print("Video ID: ");
            String id = sc.nextLine();

            System.out.print("Video Data: ");
            String data = sc.nextLine();

            cache.addVideo(new Video(id, data));
        }

        while (true) {

            System.out.println("\n1. Get Video");
            System.out.println("2. Show Cache Statistics");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter video ID: ");
                String id = sc.nextLine();

                cache.getVideo(id);

            } else if (choice == 2) {

                cache.getStatistics();

            } else {
                break;
            }
        }

        sc.close();
    }
}