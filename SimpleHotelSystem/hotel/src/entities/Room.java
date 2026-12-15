package entities;

public class Room {
    private int roomNumber;
    private String roomType;
    private boolean roomAvailable;
    
    public Room(int number, String type){
        this.roomNumber = number;
        this.roomType = type;
        this.roomAvailable = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
    public String getRoomType() {
        return roomType;
    }
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    public boolean isRoomAvailable() {
        return roomAvailable;
    }
    public void setRoomAvailable(boolean roomAvailable) {
        this.roomAvailable = roomAvailable;
    }
}
