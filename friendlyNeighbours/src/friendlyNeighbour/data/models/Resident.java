package friendlyNeighbour.data.models;

public class Resident extends User {

    private String roomNumber;

    public Resident(int userId, String fullName,
                    String phoneNumber, String roomNumber) {

        super(userId, fullName, phoneNumber);
        this.roomNumber = roomNumber;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }


}