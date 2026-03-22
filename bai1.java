import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

class User {
    private String username;

    public User() {
        this.username = "default_guest";
    }

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class Main {
    public static void main(String[] args) {
        Supplier<User> userFactory = User::new;
        User newUser = userFactory.get();

        List<User> users = Arrays.asList(
                new User("admin_01"),
                new User("manager_02"),
                new User("staff_03"),
                newUser
        );

        System.out.println("=== DANH SÁCH USERNAME ===");

        List<String> usernames = users.stream()
                .map(User::getUsername)
                .collect(Collectors.toList());

        usernames.forEach(System.out::println);
    }
}c