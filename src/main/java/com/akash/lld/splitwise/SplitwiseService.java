package com.akash.lld.splitwise;

import com.akash.lld.splitwise.splittype.EqualSplit;
import com.akash.lld.splitwise.splittype.PercentSplit;
import com.akash.lld.splitwise.splittype.Split;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class SplitwiseService {
    private static SplitwiseService instance;
    private final Map<String, User> users;
    private final Map<String, Group> groups;

    private static final String TRANSACTION_ID_PREFIX = "TXN";
    private static final AtomicInteger transactionCounter = new AtomicInteger(0);

    private SplitwiseService(){
        users = new ConcurrentHashMap<>();
        groups = new ConcurrentHashMap<>();
    }

    public static synchronized SplitwiseService getInstance() {
        if (instance == null){
            instance = new SplitwiseService();
        }
        return instance;
    }

    public void addUser(User user) {
        users.putIfAbsent(user.getId(), user);
    }

    public void addGroup(Group group) {
        groups.putIfAbsent(group.getId(), group);
    }

    public void addExpense(String groupId, Expense expense) {
        Group group = groups.get(groupId);
        if(group != null) {
            group.addExpense(expense);
            splitExpense(expense);
            updateBalances(expense);
        }
    }

    private void updateBalances(Expense expense) {
        for(Split split : expense.getSplits()) {
            User paidBy = expense.getPaidBy();
            User user = split.getUser();
            double amount = split.getAmount();

            if(!paidBy.equals(user)) {
                updateBalance(paidBy, user, amount);
                updateBalance(user, paidBy, -amount);
            }
        }
    }

    private void updateBalance(User user1, User user2, double amount) {
        String key = getBalanceKey(user1, user2);
        user1.getBalances().put(key, user1.getBalances().getOrDefault(key, 0.0) + amount);
    }

    private String getBalanceKey(User user1, User user2) {
        return user1.getId()+":"+user2.getId();
    }

    private void splitExpense(Expense expense) {
        double totalAmount = expense.getAmount();
        List<Split> splits = expense.getSplits();
        int totalSplits = splits.size();

        for(Split split : splits) {
            if(split instanceof EqualSplit) {
                double splitAmount = totalAmount/totalSplits;
                split.setAmount(splitAmount);
            } else if (split instanceof PercentSplit percentSplit) {
                double splitAmount = totalAmount * percentSplit.getPercent() / 100.0;
                split.setAmount(splitAmount);
            }
        }
    }

    public void settleBalances(String userId1, String userId2) {
        User user1 = users.get(userId1);
        User user2 = users.get(userId2);

        if (user1 != null && user2 != null) {
            String key  = getBalanceKey(user1, user2);

        }
    }
}
