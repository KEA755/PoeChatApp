import java.util.List;

public class TestQuickChat {
    public static void main(String[] args) {
        System.out.println("=== COMPREHENSIVE UNIT TESTS ===");

        // Test 1: Login object creation
        testLoginObject();

        // Test 2: Message object creation
        testMessageObject();

        // Test 3: JSON functionality
        testJSONFunctionality();

        // Test 4: Array operations
        testArrayOperations();

        // Test 5: MessageManager functionality
        testMessageManager();

        System.out.println("=== ALL TESTS COMPLETED ===");
    }

    private static void testLoginObject() {
        System.out.println("\n--- Testing Login Object ---");
        try {
            login login = new login("test", "password", "+27123456789");
            System.out.println("✓ Login object created successfully");

            String status = login.registerUser();
            if ("User registered successfully!".equals(status)) {
                System.out.println("✓ User registration successful");
            } else {
                System.out.println("✗ User registration failed");
            }
        } catch (Exception e) {
            System.out.println("✗ ERROR creating Login: " + e.getMessage());
        }
    }

    private static void testMessageObject() {
        System.out.println("\n--- Testing Message Object ---");
        try {
            Message message = new Message("+27123456789", "Hello");
            System.out.println("✓ Message object created successfully");

            boolean validRecipient = message.checkRecipientCell();
            if (validRecipient) {
                System.out.println("✓ Recipient validation working");
            } else {
                System.out.println("✗ Recipient validation failed");
            }
        } catch (Exception e) {
            System.out.println("✗ ERROR creating Message: " + e.getMessage());
        }
    }

    private static void testJSONFunctionality() {
        System.out.println("\n--- Testing JSON Functionality ---");
        try {
            // Create test messages
            Message testMessage1 = new Message("+27834557896", "Did you get the cake?");
            testMessage1.setMessageNumber(1);
            testMessage1.setSent(true);
            testMessage1.createMessageHash();

            JSONFileManager.saveMessageToJSON(testMessage1);
            System.out.println("✓ JSON storage functionality working");

            List<Message> loadedMessages = JSONFileManager.loadAllMessagesFromJSON();
            if (!loadedMessages.isEmpty()) {
                System.out.println("✓ JSON loading functionality working");
            } else {
                System.out.println("✗ JSON loading failed");
            }
        } catch (Exception e) {
            System.out.println("✗ ERROR testing JSON: " + e.getMessage());
        }
    }

    private static void testArrayOperations() {
        System.out.println("\n--- Testing Array Operations ---");
        try {
            MessageManager manager = new MessageManager(10);

            // Test data from requirements
            Message msg1 = new Message("+27834557896", "Did you get the cake?");
            msg1.setSent(true);
            msg1.setMessageNumber(1);
            msg1.createMessageHash();

            Message msg2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.");
            msg2.setStored(true);
            msg2.setMessageNumber(2);
            msg2.createMessageHash();

            // Add to arrays manually for testing
            manager.addToSentMessages(msg1);
            manager.addToStoredMessages(msg2);

            System.out.println("✓ Array population working");

            // Test longest message
            String longest = manager.findLongestSentMessage();
            if (longest.contains("Where are you?")) {
                System.out.println("✓ Longest message detection working");
            } else {
                System.out.println("✗ Longest message detection failed");
            }

        } catch (Exception e) {
            System.out.println("✗ ERROR testing array operations: " + e.getMessage());
        }
    }

    private static void testMessageManager() {
        System.out.println("\n--- Testing Message Manager ---");
        try {
            MessageManager manager = new MessageManager(5);
            System.out.println("✓ MessageManager created successfully");

            boolean canSend = manager.canSendMoreMessages();
            if (canSend) {
                System.out.println("✓ Message limit check working");
            } else {
                System.out.println("✗ Message limit check failed");
            }

        } catch (Exception e) {
            System.out.println("✗ ERROR testing MessageManager: " + e.getMessage());
        }
    }
}