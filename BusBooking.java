import java.sql.*;
import java.util.*;

public class BusBooking {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        login();          // Login Module
        searchBus();      // Search Bus Module

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/busbooking",
                "root",
                "aishu#228171"
            );

            booking(con);   // Ticket Booking Module

            payment();      // Payment Module

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // Login Module
    public static void login() {

        System.out.println("===== LOGIN =====");

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        System.out.println("Login Successful\n");
    }

    // Bus Search Module
    public static void searchBus() {

        System.out.println("===== BUS SEARCH =====");

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();

        System.out.println("Bus Found: APSRTC Super Luxury\n");
    }

    // Booking Module (Database)
    public static void booking(Connection con) throws Exception {

        System.out.println("===== BOOK TICKET =====");

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();

        System.out.print("Enter Seat Number: ");
        int seat = sc.nextInt();

        String query = "INSERT INTO tickets(name,source,destination,seatno) VALUES(?,?,?,?)";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setString(1, name);
        pst.setString(2, source);
        pst.setString(3, dest);
        pst.setInt(4, seat);

        pst.executeUpdate();

        System.out.println("Ticket Booked Successfully!\n");

        sc.nextLine(); // clear buffer
    }

    // Payment Module
    public static void payment() {

        System.out.println("===== PAYMENT =====");

        System.out.println("1. UPI");
        System.out.println("2. Card");

        System.out.print("Select Payment Method: ");
        int choice = sc.nextInt();

        System.out.println("Payment Successful");
    }
}