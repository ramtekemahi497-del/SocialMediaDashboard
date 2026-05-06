import java.util.*;

public class main {
    public static void main(String[] args) {

        System.out.println("Fetching Social Media Data...");

        String jsonData = ApiService.fetchData();

        if (jsonData != null) {
            List<Model> users = AnalyticsService.analyze(jsonData);

            System.out.println("\n--- Social Media Dashboard ---");

            for (Model user : users) {
                System.out.println("Username: " + user.username);
                System.out.println("Followers: " + user.followers);
                System.out.println("Likes: " + user.likes);
                System.out.println("Posts: " + user.posts);
                System.out.println("--------------------------");
            }
        } else {
            System.out.println("Failed to fetch data.");
        }
    }
}