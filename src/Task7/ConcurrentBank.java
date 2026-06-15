package Task7;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentBank {
    private final Map<String, BankAccount> accounts = new ConcurrentHashMap<>();

    public BankAccount createAccount(String accountNumber, long initialBalance) {
        BankAccount account = new BankAccount(accountNumber, initialBalance);
        accounts.put(accountNumber, account);
        return account;
    }

    public boolean transfer(BankAccount from, BankAccount to, long amount) {
        BankAccount firstLock = from.getAccountNumber().compareTo(to.getAccountNumber()) < 0 ? from : to;
        BankAccount secondLock = firstLock == from ? to : from;

        firstLock.getLock().lock();
        secondLock.getLock().lock();

        try {
            if (from.withdraw(amount)) {
                to.deposit(amount);
                return true;
            }
            return false;
        } finally {
            secondLock.getLock().unlock();
            firstLock.getLock().unlock();
        }
    }

    public long getTotalBalance() {
        long total = 0;
        for (BankAccount account : accounts.values()) {
            total += account.getBalance();
        }
        return total;
    }
}
