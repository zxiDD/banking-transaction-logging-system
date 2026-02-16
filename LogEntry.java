package bankinglogging;

import java.time.LocalDateTime;

public class LogEntry {
    private final int logId;
    private final String accountNumber;
    private final ActionType actionType;
    private final double amount;
    private final LocalDateTime timestamp;
    private final Status status;

    public LogEntry(int logId, String accountNumber, ActionType actionType,
                    double amount, Status status) {
        this.logId = logId;
        this.accountNumber = accountNumber;
        this.actionType = actionType;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.status = status;
    }

    public int getLogId() { 
    	return logId; 
    }
    public String getAccountNumber() {
	    return accountNumber; 
	}
    public ActionType getActionType() {
	    return actionType; 
    }
    public double getAmount() {
	    return amount; 
	}
    public LocalDateTime getTimestamp() {
	    return timestamp; 
    }
    public Status getStatus() {
	    return status; 
	}

    public String toString() {
        return "LogID: " + logId +
                ", Account: " + accountNumber +
                ", Action: " + actionType +
                ", Amount: " + amount +
                ", Status: " + status +
                ", Time: " + timestamp;
    }
}
