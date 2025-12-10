package com.akash.lld.splitwise.splittype;

import com.akash.lld.splitwise.User;

public class ExactSplit extends Split {

    public ExactSplit(User user) {
        super(user);
    }

    @Override
    public double getAmount() {
        return amount;
    }
}
