import java.util.*;

public class FlashSaleInventoryManager {

    private HashMap<String, Integer> stock = new HashMap<>();
    private LinkedList<Integer> waitingList = new LinkedList<>();

    public FlashSaleInventoryManager() {
        stock.put("IPHONE15_256GB", 100);
    }

    public void purchaseItem(String product, int userId) {
        int available = stock.getOrDefault(product, 0);

        if (available > 0) {
            stock.put(product, available - 1);
            System.out.println("Purchase successful. Remaining: " + (available - 1));
        } else {
            waitingList.add(userId);
            System.out.println("Added to waiting list: " + userId);
        }
    }

    public void checkStock(String product) {
        System.out.println(product + " stock: " + stock.getOrDefault(product, 0));
    }

    public static void main(String[] args) {
        FlashSaleInventoryManager manager = new FlashSaleInventoryManager();
        manager.checkStock("IPHONE15_256GB");
        manager.purchaseItem("IPHONE15_256GB", 101);
    }
}