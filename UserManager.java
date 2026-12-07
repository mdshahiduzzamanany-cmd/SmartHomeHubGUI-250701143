import java.util.HashMap;

public class UserManager {
    private final HashMap<String, String> users = new HashMap<>();

    public String signUp(String id, String pass) {
        if (id.isEmpty() || pass.isEmpty()) {
            return "❌ Fields cannot be empty!";
        } else if (id.equals(pass)) {
            return "❌ ID and Password cannot be same!";
        } else if (users.containsKey(id)) {
            return "❌ User already exists!";
        } else {
            users.put(id, pass);
            return "✅ Signup successful!";
        }
    }

    public boolean login(String id, String pass) {
        return users.containsKey(id) && users.get(id).equals(pass);
    }
}
