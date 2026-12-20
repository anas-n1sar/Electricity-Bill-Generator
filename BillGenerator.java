import java.util.Scanner;

public class BillGenerator {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in); // Created once outside the loop

        while (true) { // mainMenu loop, always true
            System.out.println("\n---------ELECTRICITY BILL GENERATOR---------");
            System.out.println("1. Access Admin Panel");
            System.out.println("2. View/Pay Bill (Customer Portal)");
            System.out.println("3. Exit");
            System.out.println("--------------------------------------------");
            System.out.print("Enter your choice (1-3): ");

            String mainChoice = scan.next(); // mainMenu Choice
            switch (mainChoice) {

                case "1": // start of adminMenu
                    boolean inAdmin = true;
                    while (inAdmin) { // adminMenu loop, always true except upon exit
                        System.out.println("\n---------ADMIN PANEL---------");
                        System.out.println("1. Add New Customer");
                        System.out.println("2. Generate Bill");
                        System.out.println("3. Back to Main Menu");
                        System.out.println("-----------------------------");
                        System.out.print("Enter your choice (1-3): ");

                        String adminChoice = scan.next();
                        switch (adminChoice) {
                            case "1":
                                System.out.println("\nAdding New Customer...");
                                break;
                            case "2":
                                System.out.println("\nGenerating Bill...");
                                break;
                            case "3":
                                inAdmin = false;
                                break;
                            default:
                                System.out.println("\nInvalid choice. Enter 1-3.");
                        }
                    }
                    break; // end of adminMenu

                case "2": // start of customerMenu
                    boolean inCustomer = true;
                    while (inCustomer) {
                        System.out.println("\n---------CUSTOMER PORTAL---------");
                        System.out.println("1. View Latest Bill");
                        System.out.println("2. Pay Bill");
                        System.out.println("3. Back to Main Menu");
                        System.out.println("---------------------------------");
                        System.out.print("Enter your choice (1-3): ");

                        String customerChoice = scan.next();
                        switch (customerChoice) {
                            case "1":
                                System.out.println("\nShowing latest bill...");
                                break;
                            case "2":
                                System.out.println("\nProcessing payment...");
                                break;
                            case "3":
                                inCustomer = false;
                                break;
                            default:
                                System.out.println("\nInvalid choice. Enter 1-3.");
                        }
                    }
                    break; // end of customerMenu

                case "3":
                    System.out.println("\nBye!");
                    scan.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("\nInvalid choice. Enter 1-3.");
            }
        }
    }
}
