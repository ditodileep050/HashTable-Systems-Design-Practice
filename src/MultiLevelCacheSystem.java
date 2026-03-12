import java.util.*;

public class MultiLevelCacheSystem {

    private HashMap<String, String> L1 = new HashMap<>();
    private HashMap<String, String> L2 = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id)) {
            return "L1 Cache HIT";
        }

        if (L2.containsKey(id)) {
            L1.put(id, L2.get(id));
            return "L2 Cache HIT -> Promoted to L1";
        }

        L2.put(id, "VideoData");
        return "Database HIT -> Added to L2";
    }

    public static void main(String[] args) {

        MultiLevelCacheSystem cache = new MultiLevelCacheSystem();

        System.out.println(cache.getVideo("video1"));
        System.out.println(cache.getVideo("video1"));
    }
}