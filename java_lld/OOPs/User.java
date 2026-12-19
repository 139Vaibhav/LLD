package java_lld.OOPs;

public class User {
    private final String name;
    private final String email;

    public User(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name: " + name);
        }
        if (email == null || !email.contains("@") || email.startsWith("@") || email.endsWith("@")) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        this.name = name.trim();
        this.email = email.trim();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void login() {
        System.out.println(name + " logged in");
    }

    public static void main(String[] args) {
        User u1 = new User("Vaibhav", "vks@gmail.com");
        System.out.println("name: " + u1.getName() + " email: " + u1.getEmail());
        u1.login();
    }
}