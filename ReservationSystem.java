import java.util.*;

public class ReservationSystem {

    // Global Scanner and Databases
    static Scanner sc = new Scanner(System.in);
    static Map<String, Reservation> reservations = new HashMap<>();
    static Map<String, String> users = new HashMap<>();

    public static void main(String[] args) {
        users.put("admin", "1234"); // default login

        if (login()) {
            System.out.println("\nLogin Successful!");
            mainMenu();
        } else {
            System.out.println("Access Denied. Exiting...");
        }
    }

    // ================= LOGIN =================
    static boolean login() {
        System.out.println("===== ONLINE RAILWAY RESERVATION SYSTEM =====");
        System.out.print("Enter User ID: ");
        String uid = sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        return users.containsKey(uid) && users.get(uid).equals(pwd);
    }

    // ================= MAIN MENU =================
    static void mainMenu() {
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Make Reservation");
            System.out.println("2. Cancel Reservation");
            System.out.println("3. View All Reservations");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int ch = getIntInput();

            switch (ch) {
                case 1 -> makeReservation();
                case 2 -> cancelReservation();
                case 3 -> viewAllReservations();
                case 4 -> {
                    System.out.println("Thank you for using the system.");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ================= MAKE RESERVATION =================
    static void makeReservation() {
        System.out.println("\n===== MAKE RESERVATION =====");

        String pnr = "PNR" + (reservations.size() + 1);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = getIntInput();

        System.out.print("Enter Train Number: ");
        String trainNo = sc.nextLine();

        System.out.print("Enter Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Enter Class Type (Sleeper/AC): ");
        String classType = sc.nextLine();

        System.out.print("Enter Date of Journey (dd-mm-yyyy): ");
        String doj = sc.nextLine();

        System.out.print("From (Station): ");
        String from = sc.nextLine();

        System.out.print("To (Destination): ");
        String to = sc.nextLine();

        Reservation r = new Reservation(
                pnr, name, age, trainNo, trainName, classType, doj, from, to
        );

        reservations.put(pnr, r);

        System.out.println("\nReservation Successful!");
        System.out.println("Your PNR Number is: " + pnr);
    }

    // ================= CANCEL RESERVATION =================
    static void cancelReservation() {
        System.out.println("\n===== CANCEL RESERVATION =====");
        System.out.print("Enter PNR Number: ");
        String pnr = sc.nextLine();

        if (reservations.containsKey(pnr)) {
            System.out.println("\nReservation Found:");
            System.out.println(reservations.get(pnr));

            System.out.print("Confirm cancellation? (yes/no): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("yes")) {
                reservations.remove(pnr);
                System.out.println("Reservation Cancelled Successfully.");
            } else {
                System.out.println("Cancellation Aborted.");
            }
        } else {
            System.out.println("Invalid PNR! No reservation found.");
        }
    }

    // ================= VIEW ALL RESERVATIONS =================
    static void viewAllReservations() {
        System.out.println("\n===== ALL RESERVATIONS =====");

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation r : reservations.values()) {
            System.out.println("-------------------------------");
            System.out.println(r);
        }
    }

    // ================= HELPER METHOD =================
    static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid input. Enter again: ");
            }
        }
    }
}

// ================= RESERVATION CLASS =================
class Reservation {
    String pnr, name, trainNo, trainName, classType, doj, from, to;
    int age;

    Reservation(String pnr, String name, int age,
                String trainNo, String trainName, String classType,
                String doj, String from, String to) {

        this.pnr = pnr;
        this.name = name;
        this.age = age;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.doj = doj;
        this.from = from;
        this.to = to;
    }

    public String toString() {
        return "PNR: " + pnr +
                "\nName: " + name +
                "\nAge: " + age +
                "\nTrain No: " + trainNo +
                "\nTrain Name: " + trainName +
                "\nClass: " + classType +
                "\nDate of Journey: " + doj +
                "\nFrom: " + from +
                "\nTo: " + to;
    }
}
