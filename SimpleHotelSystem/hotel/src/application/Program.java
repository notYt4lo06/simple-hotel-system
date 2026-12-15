package application;

import java.util.Scanner;

import entities.Room;
import utils.Hotel;

public class Program {
    public static void main(String[] args) throws Exception {
       Scanner sc = new Scanner(System.in);
       boolean systemOn = true;

       Hotel hotel = new Hotel();
       int number;

       System.out.println("==========================");
       System.out.println("======VEILSIDE HOTEL======");
       System.out.println("==========================");

       System.out.println();
       
       while(systemOn){
           System.out.println("Select the operation: \n1- Book a room \n2- List rooms \n3- Cancel reservation \n4- Add a new room \n0- Exit");

           int operation = sc.nextInt();

           switch (operation) {
            case 0:
                System.out.println("Shutting down system...");
                systemOn = false;

                break;
           
            case 1:
                System.out.println("Type in the room number: ");
                number = sc.nextInt();
                hotel.reserveRoom(number);

                break;
           
            case 2:
                hotel.listRooms();

                break;
           
            case 3:
                System.out.println("Type in the room number: ");
                number = sc.nextInt();
                hotel.cancelReservation(number);

                break;
           
            case 4:
                System.out.println("Type in the room number:");
                number = sc.nextInt();

                System.out.println("Choose the room type: \n1- Simple \n2- Double \n3- Premium \n4- Exotic");

                int optionType = sc.nextInt();
                String selectedType = "";

                switch (optionType) {
                    case 1:
                        selectedType = "Simple";
                        break;
                    case 2:
                        selectedType = "Double";
                        break;
                    case 3:
                        selectedType = "Premium";
                        break;
                    case 4:
                        selectedType = "Exotic";
                        break;
                
                    default:
                        System.out.println("Invalid Option: Please select a valid type of room.");
                        break;
                }

                Room r = new Room(number, selectedType);
                hotel.addRooms(r);

                break;
           
            
            default:
                System.out.println("Invalid operation: Please select a valid operation.");
                break;
           }
       }

       sc.close();
    }
}
