import java.io.Serializable;
import java.util.Date;

public class Recharge implements Serializable {
    private static final long serialVersionUID = 1L;

    private String mobileNumber;
    private String operator;
    private double amount;
    private Date timestamp;

    public Recharge(String mobileNumber, String operator, double amount) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
        this.amount = amount;
        this.timestamp = new Date();
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getOperator() {
        return operator;
    }

    public double getAmount() {
        return amount;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Recharge: " + mobileNumber + " (" + operator + ") | Amount: ₹" + amount;
    }
}
