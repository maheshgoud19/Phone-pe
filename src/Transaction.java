import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private String transactionId;
    private String senderPhone;
    private String receiverIdentifier; // Can be a Phone Number, UPI ID, or Operator Mobile No.
    private double amount;
    private String type; // "SEND", "RECEIVE", "RECHARGE"
    private Date timestamp;

    public Transaction(String senderPhone, String receiverIdentifier, double amount, String type) {
        this.transactionId = "TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.senderPhone = senderPhone;
        this.receiverIdentifier = receiverIdentifier;
        this.amount = amount;
        this.type = type;
        this.timestamp = new Date();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getSenderPhone() {
        return senderPhone;
    }

    public String getReceiverIdentifier() {
        return receiverIdentifier;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        return "Txn ID: " + transactionId + 
               " | Type: " + type + 
               " | From: " + senderPhone + 
               " | To: " + receiverIdentifier + 
               " | Amount: ₹" + amount + 
               " | Date: " + sdf.format(timestamp);
    }
}
