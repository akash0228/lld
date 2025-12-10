package com.akash.lld.couponsystem;

import java.time.LocalDate;

public class CouponSystemDemo {
    public static void main(String[] args) {
        CouponService service = new CouponService();

        service.addCoupon(new Coupon("DISC10", LocalDate.of(2025, 12, 31), 2, 10, new PercentageDiscountStrategy(10)));
        service.addCoupon(new Coupon("FLAT50", LocalDate.of(2025, 12, 31), 1, 5, new FlatDiscountStrategy(50)));

        User user = new User("U1", "Akash");
        Order order = new Order("O1", 500);

        service.applyCoupon(user, order, "DISC10");
        System.out.println("Final amount after coupon: " + order.getFinalAmount());
    }
}
