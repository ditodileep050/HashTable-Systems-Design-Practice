import java.util.*;

public class RealTimeAnalyticsDashboard {

    private HashMap<String, Integer> pageViews = new HashMap<>();

    public void processEvent(String url) {
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);
    }

    public void showTopPages() {

        pageViews.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(5)
                .forEach(System.out::println);
    }

    public static void main(String[] args) {

        RealTimeAnalyticsDashboard dash = new RealTimeAnalyticsDashboard();

        dash.processEvent("/home");
        dash.processEvent("/home");
        dash.processEvent("/sports");

        dash.showTopPages();
    }
}