public class TestQuickChat {
    public static void main(String[] args) {
        System.out.println("=== SIMPLE TEST ===");

        // Test 1: Can we create objects?
        try {
            login login = new login("test", "password", "+27123456789");
            System.out.println("✓ Login object created successfully");
        } catch (Exception e) {
            System.out.println("✗ ERROR creating Login: " + e.getMessage());
        }

        // Test 2: Can we create Message objects?
        try {
            Message message = new Message("+27123456789", "Hello");
            System.out.println("✓ Message object created successfully");
        } catch (Exception e) {
            System.out.println("✗ ERROR creating Message: " + e.getMessage());
        }

        System.out.println("=== TEST COMPLETED ===");
    }
}