package payload;

public class Payment {
    private String method;
    private String transaction_id;
    private double amount;
    private String currency;

    public Payment() {
    }

    public Payment(String method, String transaction_id, double amount, String currency) {
        this.method = method;
        this.transaction_id = transaction_id;
        this.amount = amount;
        this.currency = currency;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
