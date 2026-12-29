package friendlyNeighbour.data.models;

public abstract class User {

    private int userId;
    private String fullName;
    private String phoneNumber;

    public User(int userId, String fullName, String phoneNumber) {
        this.userId = userId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }

    public int getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}