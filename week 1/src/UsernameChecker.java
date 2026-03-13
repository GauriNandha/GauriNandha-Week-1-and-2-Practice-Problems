import java.util.*;

public class UsernameChecker {

    private HashMap<String, Integer> usernameMap = new HashMap<>();
    private HashMap<String, Integer> attemptFrequency = new HashMap<>();
    public boolean checkAvailability(String username) {
        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !usernameMap.containsKey(username);
    }
    public void registerUser(String username, int userId) {
        usernameMap.put(username, userId);
    }
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;

            if (!usernameMap.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        String dotVariant = username.replace("_", ".");
        if (!usernameMap.containsKey(dotVariant)) {
            suggestions.add(dotVariant);
        }

        return suggestions;
    }
    public String getMostAttempted() {

        String result = "";
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                result = entry.getKey();
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UsernameChecker system = new UsernameChecker();
        system.registerUser("john_doe", 1);
        system.registerUser("alice", 2);

        System.out.print("Enter username to check: ");
        String username = sc.nextLine();

        boolean available = system.checkAvailability(username);

        if (available) {
            System.out.println("Username is available.");
        } else {
            System.out.println("Username already taken.");
            System.out.println("Suggestions: " + system.suggestAlternatives(username));
        }

        System.out.println("Most attempted username: " + system.getMostAttempted());
    }
}