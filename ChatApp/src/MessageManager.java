import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MessageManager {
    private List<Message> sentMessages;
    private List<Message> disregardedMessages;
    private List<Message> storedMessages;
    private List<String> messageHashes;
    private List<String> messageIDs;
    private int totalMessagesAllowed;
    private int messagesSent;

    public MessageManager(int totalMessagesAllowed) {
        this.sentMessages = new ArrayList<>();
        this.disregardedMessages = new ArrayList<>();
        this.storedMessages = new ArrayList<>();
        this.messageHashes = new ArrayList<>();
        this.messageIDs = new ArrayList<>();
        this.totalMessagesAllowed = totalMessagesAllowed;
        this.messagesSent = 0;

        // Load existing data from JSON
        loadDataFromJSON();
    }

    private void loadDataFromJSON() {
        List<Message> allMessages = JSONFileManager.loadAllMessagesFromJSON();
        for (Message msg : allMessages) {
            if (msg.isSent()) {
                addToSentMessages(msg);
            } else if (msg.isStored()) {
                addToStoredMessages(msg);
            } else if (msg.isDiscarded()) {
                addToDisregardedMessages(msg);
            }
        }
    }

    public void processMessage(Message message) {
        if (!message.checkRecipientCell()) {
            System.out.println("Error: " + message.getRecipientValidationMessage());
            return;
        }

        String lengthCheck = message.checkMessageLength();
        if (!lengthCheck.equals("Message ready to send.")) {
            System.out.println(lengthCheck);
            return;
        }

        message.setMessageNumber(messagesSent + 1);
        message.createMessageHash();

        String result = message.sentMessage();

        if ("Message successfully sent.".equals(result)) {
            messagesSent++;
            addToSentMessages(message);
            message.storeMessage();
            message.displayMessageDetails();
            System.out.println("Message sent successfully!");
        } else if ("Message successfully stored.".equals(result)) {
            addToStoredMessages(message);
            message.storeMessage();
            System.out.println("Message stored for later.");
        } else if ("Press 0 to delete message.".equals(result)) {
            addToDisregardedMessages(message);
            System.out.println("Message disregarded.");
        }
    }

    // Array management methods
    protected void addToSentMessages(Message message) {
        sentMessages.add(message);
        messageHashes.add(message.getMessageHash());
        messageIDs.add(message.getMessageID());
    }

    protected void addToStoredMessages(Message message) {
        storedMessages.add(message);
        messageHashes.add(message.getMessageHash());
        messageIDs.add(message.getMessageID());
    }

    private void addToDisregardedMessages(Message message) {
        disregardedMessages.add(message);
        messageHashes.add(message.getMessageHash());
        messageIDs.add(message.getMessageID());
    }

    // Array operations from requirements
    public void displaySendersAndRecipients() {
        System.out.println("\n=== Senders and Recipients of Sent Messages ===");
        if (sentMessages.isEmpty()) {
            System.out.println("No sent messages found.");
            return;
        }

        for (Message msg : sentMessages) {
            System.out.println("To: " + msg.getRecipient() + " | Message: " +
                    (msg.getMessageText().length() > 30 ?
                            msg.getMessageText().substring(0, 30) + "..." : msg.getMessageText()));
        }
    }

    public String findLongestSentMessage() {
        if (sentMessages.isEmpty()) {
            return "No sent messages found.";
        }

        Message longest = sentMessages.get(0);
        for (Message msg : sentMessages) {
            if (msg.getMessageText().length() > longest.getMessageText().length()) {
                longest = msg;
            }
        }
        return longest.getMessageText();
    }

    public Message searchMessageByID(String messageID) {
        for (Message msg : sentMessages) {
            if (msg.getMessageID().equals(messageID)) {
                return msg;
            }
        }
        for (Message msg : storedMessages) {
            if (msg.getMessageID().equals(messageID)) {
                return msg;
            }
        }
        return null;
    }

    public List<Message> searchMessagesByRecipient(String recipient) {
        List<Message> results = new ArrayList<>();

        for (Message msg : sentMessages) {
            if (msg.getRecipient().equals(recipient)) {
                results.add(msg);
            }
        }
        for (Message msg : storedMessages) {
            if (msg.getRecipient().equals(recipient)) {
                results.add(msg);
            }
        }

        return results;
    }

    public boolean deleteMessageByHash(String messageHash) {
        Message toDelete = null;

        // Search in all arrays
        for (Message msg : sentMessages) {
            if (msg.getMessageHash().equals(messageHash)) {
                toDelete = msg;
                break;
            }
        }

        if (toDelete == null) {
            for (Message msg : storedMessages) {
                if (msg.getMessageHash().equals(messageHash)) {
                    toDelete = msg;
                    break;
                }
            }
        }

        if (toDelete == null) {
            for (Message msg : disregardedMessages) {
                if (msg.getMessageHash().equals(messageHash)) {
                    toDelete = msg;
                    break;
                }
            }
        }

        if (toDelete != null) {
            sentMessages.remove(toDelete);
            storedMessages.remove(toDelete);
            disregardedMessages.remove(toDelete);
            messageHashes.remove(toDelete.getMessageHash());
            messageIDs.remove(toDelete.getMessageID());

            // Update JSON file
            List<Message> allMessages = new ArrayList<>();
            allMessages.addAll(sentMessages);
            allMessages.addAll(storedMessages);
            allMessages.addAll(disregardedMessages);
            JSONFileManager.saveAllMessagesToJSON(allMessages);

            return true;
        }

        return false;
    }

    public void displayFullReport() {
        System.out.println("\n=== FULL MESSAGE REPORT ===");
        System.out.println("SENT MESSAGES:");
        if (sentMessages.isEmpty()) {
            System.out.println("  No sent messages.");
        } else {
            for (Message msg : sentMessages) {
                System.out.printf("  Hash: %s | To: %s | Message: %s%n",
                        msg.getMessageHash(), msg.getRecipient(), msg.getMessageText());
            }
        }

        System.out.println("\nSTORED MESSAGES:");
        if (storedMessages.isEmpty()) {
            System.out.println("  No stored messages.");
        } else {
            for (Message msg : storedMessages) {
                System.out.printf("  Hash: %s | To: %s | Message: %s%n",
                        msg.getMessageHash(), msg.getRecipient(), msg.getMessageText());
            }
        }

        System.out.println("\nDISREGARDED MESSAGES:");
        if (disregardedMessages.isEmpty()) {
            System.out.println("  No disregarded messages.");
        } else {
            for (Message msg : disregardedMessages) {
                System.out.printf("  Hash: %s | To: %s | Message: %s%n",
                        msg.getMessageHash(), msg.getRecipient(), msg.getMessageText());
            }
        }
    }

    // Menu for array operations
    public void displayArrayOperationsMenu(Scanner input) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n=== Array Operations Menu ===");
            System.out.println("1) Display senders and recipients of sent messages");
            System.out.println("2) Display longest sent message");
            System.out.println("3) Search for message by ID");
            System.out.println("4) Search messages by recipient");
            System.out.println("5) Delete message by hash");
            System.out.println("6) Display full report");
            System.out.println("7) Return to main menu");
            System.out.print("Enter your choice (1-7): ");

            int choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    displaySendersAndRecipients();
                    break;
                case 2:
                    String longest = findLongestSentMessage();
                    System.out.println("\nLongest sent message: " + longest);
                    break;
                case 3:
                    System.out.print("Enter message ID to search: ");
                    String searchID = input.nextLine();
                    Message foundMsg = searchMessageByID(searchID);
                    if (foundMsg != null) {
                        System.out.println("Message found:");
                        System.out.println("Recipient: " + foundMsg.getRecipient());
                        System.out.println("Message: " + foundMsg.getMessageText());
                    } else {
                        System.out.println("Message with ID " + searchID + " not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter recipient number to search: ");
                    String recipient = input.nextLine();
                    List<Message> recipientMessages = searchMessagesByRecipient(recipient);
                    if (recipientMessages.isEmpty()) {
                        System.out.println("No messages found for recipient: " + recipient);
                    } else {
                        System.out.println("Messages for " + recipient + ":");
                        for (Message msg : recipientMessages) {
                            System.out.println(" - " + msg.getMessageText());
                        }
                    }
                    break;
                case 5:
                    System.out.print("Enter message hash to delete: ");
                    String hash = input.nextLine();
                    boolean deleted = deleteMessageByHash(hash);
                    if (deleted) {
                        System.out.println("Message successfully deleted.");
                    } else {
                        System.out.println("Message with hash " + hash + " not found.");
                    }
                    break;
                case 6:
                    displayFullReport();
                    break;
                case 7:
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-7.");
            }
        }
    }

    public void showRecentMessages() {
        List<Message> recentMessages = JSONFileManager.getRecentSentMessages(5);

        if (recentMessages.isEmpty()) {
            System.out.println("No recent messages found in storage.");
            return;
        }

        System.out.println("\n=== Recent Sent Messages (from JSON storage) ===");
        for (int i = 0; i < recentMessages.size(); i++) {
            Message msg = recentMessages.get(i);
            String preview = msg.getMessageText().length() > 30 ?
                    msg.getMessageText().substring(0, 30) + "..." : msg.getMessageText();

            System.out.printf("%d. To: %s | Message: %s | ID: %s%n",
                    i + 1,
                    msg.getRecipient(),
                    preview,
                    msg.getMessageID());
        }
        System.out.println("Total messages in storage: " + recentMessages.size());
    }

    public boolean canSendMoreMessages() {
        return messagesSent < totalMessagesAllowed;
    }

    public int returnTotalMessages() {
        return messagesSent;
    }

    // Getters for unit testing
    public List<Message> getSentMessages() { return sentMessages; }
    public List<Message> getStoredMessages() { return storedMessages; }
    public List<Message> getDisregardedMessages() { return disregardedMessages; }
    public List<String> getMessageHashes() { return messageHashes; }
    public List<String> getMessageIDs() { return messageIDs; }
}