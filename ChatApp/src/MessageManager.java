import java.util.ArrayList;
import java.util.List;

public class MessageManager {
    private List<Message> messages;
    private int totalMessagesAllowed;
    private int messagesSent;

    public MessageManager(int totalMessagesAllowed) {
        this.messages = new ArrayList<>();
        this.totalMessagesAllowed = totalMessagesAllowed;
        this.messagesSent = 0;
    }

    public void processMessage(Message message) {
        // FIXED: Now using boolean check instead of int
        if (!message.checkRecipientCell()) {
            System.out.println("Error: " + message.getRecipientValidationMessage());
            return;
        }

        // Check message length
        String lengthCheck = message.checkMessageLength();
        if (!lengthCheck.equals("Message ready to send.")) {
            System.out.println(lengthCheck);
            return;
        }

        // Set message number and create hash
        message.setMessageNumber(messagesSent + 1);
        message.createMessageHash();

        // Get user choice
        String result = message.sentMessage();

        if ("Message successfully sent.".equals(result)) {
            messagesSent++;
            messages.add(message);
            message.displayMessageDetails();
            System.out.println("Message sent successfully!");
        } else if ("Message successfully stored.".equals(result)) {
            System.out.println("Message stored for later.");
        } else if ("Press 0 to delete message.".equals(result)) {
            System.out.println("Message disregarded.");
        }
    }

    public boolean canSendMoreMessages() {
        return messagesSent < totalMessagesAllowed;
    }

    public int returnTotalMessages() {
        return messagesSent;
    }

    public String printMessages() {
        if (messages.isEmpty()) {
            return "No messages sent yet.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("All Sent Messages:\n");
        for (Message msg : messages) {
            if (msg.isSent()) {
                sb.append(String.format("ID: %s | To: %s | Message: %s\n",
                        msg.getMessageID(), msg.getRecipient(),
                        msg.getMessageText().length() > 50 ?
                                msg.getMessageText().substring(0, 50) + "..." : msg.getMessageText()));
            }
        }
        return sb.toString();
    }
}