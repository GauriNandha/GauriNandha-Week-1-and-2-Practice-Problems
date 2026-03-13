import java.util.*;

public class FlashSaleInventory {

    private HashMap<String, Integer> stockMap = new HashMap<>();
    private HashMap<String, Queue<Integer>> waitingList = new HashMap<>();
    public void addProduct(String productId, int stock) {
        stockMap.put(productId, stock);
        waitingList.put(productId, new LinkedList<>());
    }
    public void checkStock(String productId) {
        int stock = stockMap.getOrDefault(productId, 0);
        System.out.println(productId + " → " + stock + " units available");
    }
    public synchronized void purchaseItem(String productId, int userId) {

        int stock = stockMap.getOrDefault(productId, 0);

        if (stock > 0) {
            stock--;
            stockMap.put(productId, stock);

            System.out.println("User " + userId +
                    " → Purchase Success, " + stock + " units remaining");
        } else {
            Queue<Integer> queue = waitingList.get(productId);
            queue.add(userId);

            System.out.println("User " + userId +
                    " → Added to waiting list, position #" + queue.size());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FlashSaleInventory system = new FlashSaleInventory();

        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine();

        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        system.addProduct(productId, stock);

        system.checkStock(productId);

        System.out.print("Enter number of users trying to purchase: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter User ID: ");
            int userId = sc.nextInt();

            system.purchaseItem(productId, userId);
        }

        sc.close();
    }
}