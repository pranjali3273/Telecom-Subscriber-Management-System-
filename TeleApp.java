import service.TelecomService;
import java.util.*;

public class TeleApp {

    public static void main(String[] args) {

        TelecomService service = new TelecomService();
        service.seed();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Add Sub \n2.Add Device \n3.Add Usage \n4.Show All \n5.Analytics \n6.Search \n7.Device Info \n8.Exit");
            System.out.print("Enter your choice: ");

            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            switch (ch) {

                // ───────── ADD SUBSCRIBER ─────────
                case 1 -> {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.println("Select Address:");
                    service.showAddresses();

                    System.out.print("Enter choice: ");
                    int addr = Integer.parseInt(sc.nextLine());

                    service.addSubscriber(id, name, addr);
                }

                // ───────── ADD DEVICE ─────────
                case 2 -> {
                    System.out.print("Enter Subscriber ID: ");
                    String sid = sc.nextLine();

                    System.out.print("Enter Device ID: ");
                    String did = sc.nextLine();

                    service.addDevice(sid, did);
                }

                // ───────── ADD USAGE ─────────
                case 3 -> {
                    System.out.print("Enter Subscriber ID: ");
                    String sid = sc.nextLine();

                    System.out.print("Enter Device ID (if multiple devices): ");
                    String did = sc.nextLine();

                    System.out.print("Enter Hours: ");
                    int hours = Integer.parseInt(sc.nextLine());

                    service.addUsage(sid, did, hours);
                }

                // ───────── SHOW ALL ─────────
                case 4 -> service.showAll();

                // ───────── ANALYTICS ─────────
                case 5 -> service.analytics();

                // ───────── SEARCH ─────────
                case 6 -> {
                    System.out.println("1.By City 2.Heavy Users");
                    System.out.print("Enter your choice: ");
                    int sChoice = Integer.parseInt(sc.nextLine());

                    if (sChoice == 1) {
                        System.out.print("Enter city (Mumbai / Pune / Bangalore / Kolkata / New Delhi / Guwahati): ");
                        String city = sc.nextLine();
                        service.searchByCity(city);
                    } else if (sChoice == 2) {
                        service.searchHeavyUsers();
                    } else {
                        System.out.println("Invalid choice");
                    }
                }

                // ───────── DEVICE INFO ─────────
                case 7 -> {
                    System.out.print("Enter Device ID: ");
                    String did = sc.nextLine();

                    System.out.println("1.Name 2.Address 3.Usage 4.Bill");
                    System.out.print("Enter your choice: ");
                    int infoChoice = Integer.parseInt(sc.nextLine());

                    service.deviceInfo(did, infoChoice);
                }

                // ───────── EXIT ─────────
                case 8 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}