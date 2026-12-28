
package friendlyNeighbour.data.models;

public class User {

    private int userId;
    private String name;
    private String email;
    private String password;

    public User(int userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public boolean register() {
        return userId > 0 &&
                name != null && !name.isBlank() &&
                email != null && !email.isBlank() &&
                password != null && !password.isBlank();
    }

    public boolean login(String email, String password) {
        return this.email.equals(email) &&
                this.password.equals(password);
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
