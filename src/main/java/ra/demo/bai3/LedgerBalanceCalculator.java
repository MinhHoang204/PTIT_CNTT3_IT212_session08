package ra.demo.bai3;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

@Slf4j
@Service
@Transactional(readOnly = true)
public class LedgerBalanceCalculator {
    private static final String ACTIVE_STATUS = "ACTIVE";
    public double calculateTotalBalance(
            List<Account> accounts,
            String branch,
            boolean activeOnly) {

        if (accounts == null || accounts.isEmpty()) {
            log.info(
                    "No accounts found for branch={}, activeOnly={}",
                    branch,
                    activeOnly);
            return 0;
        }

        Predicate<Account> validAccount =
                Objects::nonNull;

        Predicate<Account> branchFilter =
                account -> Objects.equals(
                        account.getBranch(),
                        branch);

        Predicate<Account> positiveBalance =
                account -> account.getBalance() > 0;

        Predicate<Account> activeFilter =
                account -> !activeOnly
                        || ACTIVE_STATUS.equals(
                        account.getStatus());

        long accountCount =
                accounts.stream()
                        .filter(validAccount)
                        .count();

        double totalBalance =
                accounts.stream()
                        .filter(validAccount)
                        .filter(branchFilter)
                        .filter(activeFilter)
                        .filter(positiveBalance)
                        .mapToDouble(Account::getBalance)
                        .sum();

        log.info(
                "Calculated ledger balance. branch={}, activeOnly={}, processedAccounts={}, totalBalance={}",
                branch,
                activeOnly,
                accountCount,
                totalBalance);

        return totalBalance;
    }
}