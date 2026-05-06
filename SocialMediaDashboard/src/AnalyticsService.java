import com.google.gson.*;
import java.util.*;

public class AnalyticsService {

    public static List<Model> analyze(String jsonData) {
        List<Model> users = new ArrayList<>();

        JsonArray array = JsonParser.parseString(jsonData).getAsJsonArray();

        for (JsonElement element : array) {
            JsonObject obj = element.getAsJsonObject();

            String username = obj.get("username").getAsString();

            // Dummy analytics (random values)
            int followers = (int)(Math.random() * 10000);
            int likes = (int)(Math.random() * 5000);
            int posts = (int)(Math.random() * 200);

            users.add(new Model(username, followers, likes, posts));
        }

        return users;
    }
}