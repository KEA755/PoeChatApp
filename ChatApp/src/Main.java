import java.util.Scanner;

public class Main {
    private static boolean isLoggedIn = false;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to QuickChat Registration!");

        // Step 1: Registration
        System.out.print("Enter User Name: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter phone Number with country code (e.g., +27123456456): ");
        String cellNumber = input.nextLine();

        // CREATE LOGIN OBJECT
        login user = new login(username, password, cellNumber);

        // DISPLAY THE registration status
        System.out.println(user.registerUser());

        // Step 2: Login
        System.out.println("\nPlease log in to continue");

        System.out.print("Please enter username: ");
        String loginUsername = input.nextLine();

        System.out.print("Please enter your password: ");
        String loginPassword = input.nextLine();

        System.out.print("Please enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Please enter last name: ");
        String lastName = input.nextLine();

        // Display login status
        String loginMessage = user.returnLoginStatus(firstName, lastName, loginUsername, loginPassword);
        System.out.println(loginMessage);

        // Check if login was successful
        if (loginMessage.toLowerCase().contains("great to see you")) {
            isLoggedIn = true;
            System.out.println("Login successful! Starting QuickChat...");
            startChatApplication(input);
        } else {
            System.out.println("Login failed. Cannot access messaging features.");
        }

        input.close();
    }

    private static void startChatApplication(Scanner input) {
        System.out.println("\n=== Welcome to QuickChat ===");

        // Ask user how many messages they want to send
        System.out.print("How many messages do you wish to send? ");
        int totalMessages = input.nextInt();
        input.nextLine(); // consume newline

        MessageManager messageManager = new MessageManager(totalMessages);

        boolean running = true;
        while (running && isLoggedIn) {
            displayMenu();
            int choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    if (messageManager.canSendMoreMessages()) {
                        sendMessage(input, messageManager);
                    } else {
                        System.out.println("You have reached your message limit of " + totalMessages + " messages.");
                    }
                    break;
                case 2:
                    messageManager.showRecentMessages();
                    break;
                case 3:
                    messageManager.displayArrayOperationsMenu(input);
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        }

        // Display total messages sent
        System.out.println("\nTotal messages sent: " + messageManager.returnTotalMessages());
    }

    private static void displayMenu() {
        System.out.println("\n=== QuickChat Menu ===");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Array Operations");
        System.out.println("4) Quit");
        System.out.print("Enter your choice (1-4): ");
    }

    private static void sendMessage(Scanner input, MessageManager messageManager) {
        System.out.println("\n--- Send New Message ---");

        System.out.print("Enter recipient's cell number (with country code, e.g., +27123456789): ");
        String recipient = input.nextLine();

        System.out.print("Enter your message (max 250 characters): ");
        String messageText = input.nextLine();

        // Create and process message
        Message message = new Message(recipient, messageText);
        messageManager.processMessage(message);
    }
}