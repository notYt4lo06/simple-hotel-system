package utils;

import java.util.ArrayList;

import entities.Room;

public class Hotel {
    ArrayList<Room> rooms = new ArrayList<>();

    public void addRooms(Room room) {
        rooms.add(room);
    }

    public void listRooms(){
        System.out.println("========================");
        System.out.println("      Room's List:");
        System.out.println("========================");

        for (int i = 0; i<rooms.size(); i++){
            System.out.println("Number: " + rooms.get(i).getRoomNumber());
            System.out.println("Type: " + rooms.get(i).getRoomType());

            if (rooms.get(i).isRoomAvailable()){
                System.out.println("Availability: Available");
            } else {
                System.out.println("Availability: Not Available");
            }

            System.out.println();
        }
    }

    public void reserveRoom(int roomNumber){
        for (int i = 0; i < rooms.size(); i++){
            
            if (rooms.get(i).getRoomNumber() == roomNumber){
                if (rooms.get(i).isRoomAvailable()){

                    rooms.get(i).setRoomAvailable(false);
                    System.out.println("Room has been reserved.");
                } else {
                    System.out.println("Room not available.");
                }
                return;
            }
        }
        System.out.println("Room not found.");

    }

    public void cancelReservation(int roomNumber){

        for(int i = 0; i < rooms.size(); i++){
            if (rooms.get(i).getRoomNumber() == roomNumber){
                if (rooms.get(i).isRoomAvailable()){

                    System.out.println("Room was not reserved.");
                }
                else {
                    rooms.get(i).setRoomAvailable(true);
                    System.out.println("Reservation cancelled sucessfully.");
                }
            }
        }
        System.out.println("Room not found.");
    }
}
