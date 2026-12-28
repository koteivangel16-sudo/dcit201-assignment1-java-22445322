package Q1_Encapsulation;

public class MoMoWallet {
    public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException(
                "Phone number must be 10 digits starting with 0"
            );
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                "PIN must be exactly 4 digits"
            );
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;

        // Withdrawal Method
public boolean withdraw(double amount, String pin) {

    // Check if PIN is correct
    if (pin == null || !this.pin.equals(pin)) {
        return false;
    }

    // Check if amount is valid and balance is sufficient
    if (amount <= 0 || amount > balance) {
        return false;
    }

    // Check daily withdrawal limit
    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }

    // Complete withdrawal
    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;

    return true;
    // Change PIN Method
public boolean changePin(String oldPin, String newPin) {

    if (oldPin == null || !this.pin.equals(oldPin)) {
        return false;
    }

    if (newPin == null || !newPin.matches("\\d{4}")) {
        return false;
    }

    if (newPin.equals(oldPin)) {
        return false;
    }

    this.pin = newPin;

    return true;
    // Getter Methods
public String getOwnerName() {
    return ownerName;
}

public String getPhoneNumber() {
    return phoneNumber;
}

public double getBalance() {
    return balance;
}

public int getTransactionCount() {
    return transactionCount;
}

// Masked Phone Number
public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
}

// Display Wallet Information
@Override
public String toString() {
    return String.format(
        "%s (%s): GHS %.2f",
        ownerName,
        getMaskedPhone(),
        balance
    );
}
}
    }
  

    