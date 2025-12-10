package com.akash.lld.couponsystem;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Coupon {

    private String code;
    private LocalDate expiryDate;
    private int maxUsagePerUser;
    private int maxUsageGlobal;
    private DiscountStrategy discountStrategy;
    private Map<String, Integer> userUsage;
    private int globalUsage;

    public Coupon(String code, LocalDate expiryDate, int maxUsagePerUser, int maxUsageGlobal, DiscountStrategy discountStrategy){
        this.code = code;
        this.expiryDate = expiryDate;
        this.maxUsagePerUser = maxUsagePerUser;
        this.maxUsageGlobal = maxUsageGlobal;
        this.discountStrategy = discountStrategy;
        this.userUsage = new HashMap<>();
        this.globalUsage = 0;
    }

    public String getCode() {
        return code;
    }

    public boolean isValid(User user) {
        if (LocalDate.now().isAfter(expiryDate)) return  false;
        if (globalUsage >= maxUsageGlobal) return false;
        int usageByUser = userUsage.getOrDefault(user.getId(), 0);
        return usageByUser < maxUsagePerUser;
    }

    public double apply(Order order, User user) {
        if (!isValid(user)) throw new IllegalArgumentException("Coupon not valid");
        globalUsage++;
        userUsage.put(user.getId(), userUsage.getOrDefault(user.getId(), 0)+1);
        return discountStrategy.applyDiscount(order.getAmount());
    }
}
