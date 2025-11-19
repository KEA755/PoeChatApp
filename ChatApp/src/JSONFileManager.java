import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JSONFileManager {
    private static final String MESSAGES_FILE = "messages.json";

    // Save a single message to JSON file
    public static void saveMessageToJSON(Message message) {
        List<Message> allMessages = loadAllMessagesFromJSON();
        allMessages.add(message);
        saveAllMessagesToJSON(allMessages);
    }

    // Save all messages to JSON file using manual JSON formatting
    public static void saveAllMessagesToJSON(List<Message> messages) {
        try (FileWriter writer = new FileWriter(MESSAGES_FILE)) {
            writer.write("[\n");
            for (int i = 0; i < messages.size(); i++) {
                Message msg = messages.get(i);
                writer.write("  {\n");
                writer.write("    \"messageID\": \"" + escapeJson(msg.getMessageID()) + "\",\n");
                writer.write("    \"recipient\": \"" + escapeJson(msg.getRecipient()) + "\",\n");
                writer.write("    \"messageText\": \"" + escapeJson(msg.getMessageText()) + "\",\n");
                writer.write("    \"messageHash\": \"" + escapeJson(msg.getMessageHash()) + "\",\n");
                writer.write("    \"messageNumber\": " + msg.getMessageNumber() + ",\n");
                writer.write("    \"sent\": " + msg.isSent() + ",\n");
                writer.write("    \"stored\": " + msg.isStored() + ",\n");
                writer.write("    \"discarded\": " + msg.isDiscarded() + "\n");
                writer.write("  }");
                if (i < messages.size() - 1) {
                    writer.write(",");
                }
                writer.write("\n");
            }
            writer.write("]");
            System.out.println("✓ Messages successfully saved to " + MESSAGES_FILE);
        } catch (IOException e) {
            System.out.println("✗ Error saving messages to JSON: " + e.getMessage());
        }
    }

    // Load all messages from JSON file using manual parsing
    public static List<Message> loadAllMessagesFromJSON() {
        File file = new File(MESSAGES_FILE);
        if (!file.exists()) {
            // Create sample test data if file doesn't exist
            createSampleTestData();
            return loadAllMessagesFromJSON(); // Recursive call to load the created data
        }

        List<Message> messages = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(MESSAGES_FILE))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }

            String jsonContent = content.toString().trim();
            if (!jsonContent.startsWith("[") || !jsonContent.endsWith("]")) {
                return new ArrayList<>();
            }

            // Simple JSON parsing
            String objectsContent = jsonContent.substring(1, jsonContent.length() - 1).trim();
            if (objectsContent.isEmpty()) {
                return new ArrayList<>();
            }

            // Split objects
            String[] objects = objectsContent.split("\\},\\s*\\{");
            for (int i = 0; i < objects.length; i++) {
                String objStr = objects[i];
                if (i > 0) objStr = "{" + objStr;
                if (i < objects.length - 1) objStr = objStr + "}";

                Message msg = parseMessageFromJSON(objStr);
                if (msg != null) {
                    messages.add(msg);
                }
            }

        } catch (IOException e) {
            System.out.println("✗ Error loading messages from JSON: " + e.getMessage());
        }
        return messages;
    }

    // Simple JSON parser for Message objects
    private static Message parseMessageFromJSON(String jsonStr) {
        try {
            String recipient = extractJsonValue(jsonStr, "recipient");
            String messageText = extractJsonValue(jsonStr, "messageText");

            if (recipient == null || messageText == null) {
                return null;
            }

            Message message = new Message(recipient, messageText);

            // Set additional fields
            String messageID = extractJsonValue(jsonStr, "messageID");
            if (messageID != null) {
                message.setMessageID(messageID);
            }

            String messageHash = extractJsonValue(jsonStr, "messageHash");
            if (messageHash != null) {
                message.setMessageHash(messageHash);
            }

            String messageNumberStr = extractJsonValue(jsonStr, "messageNumber");
            if (messageNumberStr != null) {
                try {
                    message.setMessageNumber(Integer.parseInt(messageNumberStr));
                } catch (NumberFormatException e) {
                    // Ignore, use default
                }
            }

            // Set status flags
            String sentStr = extractJsonValue(jsonStr, "sent");
            if (sentStr != null && sentStr.equalsIgnoreCase("true")) {
                message.setSent(true);
            }

            String storedStr = extractJsonValue(jsonStr, "stored");
            if (storedStr != null && storedStr.equalsIgnoreCase("true")) {
                message.setStored(true);
            }

            String discardedStr = extractJsonValue(jsonStr, "discarded");
            if (discardedStr != null && discardedStr.equalsIgnoreCase("true")) {
                message.setDiscarded(true);
            }

            return message;

        } catch (Exception e) {
            System.out.println("Error parsing message from JSON: " + e.getMessage());
            return null;
        }
    }

    // Helper method to extract values from simple JSON
    private static String extractJsonValue(String json, String key) {
        String searchKey = "\"" + key + "\":";
        int keyIndex = json.indexOf(searchKey);
        if (keyIndex == -1) return null;

        int valueStart = keyIndex + searchKey.length();
        int valueEnd = json.indexOf(",", valueStart);
        if (valueEnd == -1) valueEnd = json.indexOf("}", valueStart);
        if (valueEnd == -1) return null;

        String value = json.substring(valueStart, valueEnd).trim();

        // Remove quotes for string values
        if (value.startsWith("\"") && value.endsWith("\"")) {
            value = value.substring(1, value.length() - 1);
        }

        return unescapeJson(value);
    }

    // Escape special JSON characters
    private static String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    // Unescape JSON characters
    private static String unescapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\\"", "\"")
                .replace("\\\\", "\\")
                .replace("\\n", "\n")
                .replace("\\r", "\r")
                .replace("\\t", "\t");
    }

    // Create sample test data based on requirements
    private static void createSampleTestData() {
        System.out.println("Creating sample test data...");

        List<Message> sampleMessages = new ArrayList<>();

        // Test Data Message 1 - Sent
        Message msg1 = new Message("+27834557896", "Did you get the cake?");
        msg1.setMessageID("1000000001");
        msg1.setMessageNumber(1);
        msg1.setSent(true);
        msg1.createMessageHash();
        sampleMessages.add(msg1);

        // Test Data Message 2 - Stored
        Message msg2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.");
        msg2.setMessageID("1000000002");
        msg2.setMessageNumber(2);
        msg2.setStored(true);
        msg2.createMessageHash();
        sampleMessages.add(msg2);

        // Test Data Message 3 - Disregarded
        Message msg3 = new Message("+27834484567", "Yohoooo, I am at your gate.");
        msg3.setMessageID("1000000003");
        msg3.setMessageNumber(3);
        msg3.setDiscarded(true);
        msg3.createMessageHash();
        sampleMessages.add(msg3);

        // Test Data Message 4 - Sent
        Message msg4 = new Message("0838884567", "It is dinner time!");
        msg4.setMessageID("1000000004");
        msg4.setMessageNumber(4);
        msg4.setSent(true);
        msg4.createMessageHash();
        sampleMessages.add(msg4);

        // Test Data Message 5 - Stored
        Message msg5 = new Message("+27838884567", "Ok, I am leaving without you.");
        msg5.setMessageID("1000000005");
        msg5.setMessageNumber(5);
        msg5.setStored(true);
        msg5.createMessageHash();
        sampleMessages.add(msg5);

        saveAllMessagesToJSON(sampleMessages);
        System.out.println("Sample test data created successfully!");
    }

    // Get recent sent messages
    public static List<Message> getRecentSentMessages(int count) {
        List<Message> allMessages = loadAllMessagesFromJSON();
        List<Message> sentMessages = new ArrayList<>();

        // Filter only sent messages
        for (Message msg : allMessages) {
            if (msg.isSent()) {
                sentMessages.add(msg);
            }
        }

        // Return the most recent 'count' messages
        int startIndex = Math.max(0, sentMessages.size() - count);
        return sentMessages.subList(startIndex, sentMessages.size());
    }

    // Get statistics about stored messages
    public static void displayMessageStatistics() {
        List<Message> allMessages = loadAllMessagesFromJSON();
        int sentCount = 0;
        int storedCount = 0;
        int discardedCount = 0;

        for (Message msg : allMessages) {
            if (msg.isSent()) sentCount++;
            if (msg.isStored()) storedCount++;
            if (msg.isDiscarded()) discardedCount++;
        }

        System.out.println("\n=== Message Statistics ===");
        System.out.println("Total messages in storage: " + allMessages.size());
        System.out.println("Sent messages: " + sentCount);
        System.out.println("Stored messages: " + storedCount);
        System.out.println("Discarded messages: " + discardedCount);
    }
}