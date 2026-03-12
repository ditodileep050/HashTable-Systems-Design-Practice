import java.util.*;

public class APIRateLimiter {

    private HashMap<String, Integer> requests = new HashMap<>();
    private int limit = 5;

    public boolean checkRateLimit(String client) {

        int count = requests.getOrDefault(client, 0);

        if (count >= limit) {
            return false;
        }

        requests.put(client, count + 1);
        return true;
    }

    public static void main(String[] args) {

        APIRateLimiter limiter = new APIRateLimiter();

        for (int i = 0; i < 7; i++) {
            System.out.println(limiter.checkRateLimit("client1"));
        }
    }
}