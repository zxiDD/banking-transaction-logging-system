package bankinglogging;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

class LogManager {

    private List<LogEntry> allLogs = new ArrayList<>();
    private Map<String, List<LogEntry>> accountLogs = new HashMap<>();
    private Map<ActionType, List<LogEntry>> actionLogs = new HashMap<>();
    private Deque<LogEntry> recentLogs = new LinkedList<>();
    private AtomicInteger idGenerator = new AtomicInteger(1);

    public void addLog(String accountNumber, ActionType actionType,
                       double amount, Status status) {

        int id = idGenerator.getAndIncrement();
        LogEntry log = new LogEntry(id, accountNumber, actionType, amount, status);

        allLogs.add(log);

        accountLogs
            .computeIfAbsent(accountNumber, k -> new ArrayList<>())
            .add(log);

        actionLogs
            .computeIfAbsent(actionType, k -> new ArrayList<>())
            .add(log);

        recentLogs.addLast(log);
    }

    public List<LogEntry> getLogsByAccount(String accountNumber) {
        return accountLogs.getOrDefault(accountNumber, new ArrayList<>());
    }

    public List<LogEntry> getRecentLogs(int n) {
        List<LogEntry> result = new ArrayList<>();
        Iterator<LogEntry> iterator = recentLogs.descendingIterator();

        while (iterator.hasNext() && n-- > 0) {
            result.add(iterator.next());
        }

        return result;
    }

    public List<LogEntry> detectSuspicious() {
        SuspiciousDetector detector = new SuspiciousActivityDetector();
        return detector.detect(allLogs);
    }

    public List<LogEntry> searchByAction(ActionType type) {
        return actionLogs.getOrDefault(type, new ArrayList<>());
    }
}
