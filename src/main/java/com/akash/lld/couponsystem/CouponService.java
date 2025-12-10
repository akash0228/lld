package com.akash.lld.couponsystem;

import java.util.HashMap;
import java.util.Map;

public class CouponService {
    private Map<String, Coupon> coupons;

    public CouponService(){
        coupons = new HashMap<>();
    }

    public void addCoupon(Coupon coupon){
        coupons.put(coupon.getCode(), coupon);
    }

    public void applyCoupon(User user, Order order, String code) {
        Coupon coupon = coupons.get(code);
        if (coupon == null) throw new IllegalArgumentException("Coupon not found");
        double finalAmount = coupon.apply(order, user);
        order.setFinalAmount(finalAmount);
    }
}
