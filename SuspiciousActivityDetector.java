package bankinglogging;

import java.util.*;

class SuspiciousActivityDetector implements SuspiciousDetector {

    public List<LogEntry> detect(List<LogEntry> logs) {
        List<LogEntry> suspicious = new ArrayList<>();

        Map<String, List<LogEntry>> accountMap = new HashMap<>();

        for (LogEntry log: logs) {
            accountMap
                .computeIfAbsent(log.getAccountNumber(), k -> new ArrayList<>())
                .add(log);
        }

        for (String account: accountMap.keySet()) {
            List<LogEntry> accountLogs = accountMap.get(account);

            for (int i = 0; i < accountLogs.size(); i++) {

                LogEntry current = accountLogs.get(i);

                if (current.getActionType() == ActionType.WITHDRAW &&
                        current.getAmount() > 50000) {
                    suspicious.add(current);
                }

                int failedCount = 0;
                int start = Math.max(0, i - 4);

                for (int j = start; j <= i; j++) {
                    if (accountLogs.get(j).getActionType() == ActionType.FAILED_LOGIN) {
                        failedCount++;
                    }
                }

                if (failedCount > 3) {
                    suspicious.add(current);
                }
            }
        }

        return suspicious;
    }
}
