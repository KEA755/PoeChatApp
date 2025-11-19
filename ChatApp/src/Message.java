import javax.swing.JOptionPane;
import java.util.Random;

public class Message {
    private String messageID;
    private String recipient;
    private String messageText;
    private String messageHash;
    private int messageNumber;
    private boolean isSent;
    private boolean isStored;
    private boolean isDiscarded;

    public Message(String recipient, String messageText) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.messageText = messageText;
        this.isSent = false;
        this.isStored = false;
        this.isDiscarded = false;
    }

    private String generateMessageID() {
        Random random = new Random();
        long id = 1000000000L + random.nextInt(900000000);
        return String.valueOf(id);
    }

    public boolean checkMessageID() {
        return messageID != null && messageID.length() == 10;
    }

    public boolean checkRecipientCell() {
        if (recipient == null || recipient.isEmpty()) {
            return false;
        }

        if (!recipient.startsWith("+")) {
            return false;
        }

        String numberPart = recipient.substring(1);
        return numberPart.length() <= 15 && numberPart.matches("\\d+");
    }

    public String getRecipientValidationMessage() {
        if (checkRecipientCell()) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    public String checkMessageLength() {
        if (messageText == null) {
            return "Message exceeds 250 characters by 250, please reduce size.";
        }

        int length = messageText.length();
        if (length > 250) {
            int excess = length - 250;
            return "Message exceeds 250 characters by " + excess + ", please reduce size.";
        } else {
            return "Message ready to send.";
        }
    }

    public String createMessageHash() {
        if (messageText == null || messageText.isEmpty()) {
            return "00:0:EMPTY";
        }

        String[] words = messageText.split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;

        // Clean words (remove punctuation)
        firstWord = firstWord.replaceAll("[^a-zA-Z0-9]", "");
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");

        String firstTwoDigits = messageID.substring(0, 2);
        this.messageHash = firstTwoDigits + ":" + messageNumber + ":" +
                firstWord.toUpperCase() + lastWord.toUpperCase();

        return this.messageHash;
    }

    public String sentMessage(int choice) {
        switch (choice) {
            case 1: // Send Message
                this.isSent = true;
                this.isStored = false;
                this.isDiscarded = false;
                return "Message successfully sent.";
            case 2: // Disregard Message
                this.isSent = false;
                this.isStored = false;
                this.isDiscarded = true;
                return "Press 0 to delete message.";
            case 3: // Store Message
                this.isSent = false;
                this.isStored = true;
                this.isDiscarded = false;
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Operation cancelled.";
        }
    }

    public String sentMessage() {
        String[] options = {"Send Message", "Disregard Message", "Store Message to send later"};
        int choice = JOptionPane.showOptionDialog(null,
                "Message ready:\nRecipient: " + recipient + "\nMessage: " + messageText,
                "Message Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

        return sentMessage(choice + 1);
    }

    public void storeMessage() {
        JSONFileManager.saveMessageToJSON(this);
        System.out.println("Message stored in JSON file: messages.json");
        System.out.println("Message ID: " + messageID + " | Recipient: " + recipient);
    }

    public void displayMessageDetails() {
        String details = String.format(
                "Message Details:\nMessage ID: %s\nMessage Hash: %s\nRecipient: %s\nMessage: %s\nStatus: %s",
                messageID, messageHash, recipient, messageText,
                isSent ? "SENT" : (isStored ? "STORED" : "DISCARDED")
        );

        JOptionPane.showMessageDialog(null, details, "Message Sent", JOptionPane.INFORMATION_MESSAGE);
    }

    // Getters and setters
    public void setMessageNumber(int number) {
        this.messageNumber = number;
        createMessageHash();
    }

    public String getMessageID() { return messageID; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    public int getMessageNumber() { return messageNumber; }
    public boolean isSent() { return isSent; }
    public boolean isStored() { return isStored; }
    public boolean isDiscarded() { return isDiscarded; }

    // Setters for testing and JSON loading
    public void setMessageID(String id) { this.messageID = id; }
    public void setSent(boolean sent) { this.isSent = sent; }
    public void setStored(boolean stored) { this.isStored = stored; }
    public void setDiscarded(boolean discarded) { this.isDiscarded = discarded; }
    public void setMessageHash(String hash) { this.messageHash = hash; }
}