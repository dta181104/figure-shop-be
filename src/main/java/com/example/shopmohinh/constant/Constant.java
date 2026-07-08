package com.example.shopmohinh.constant;

public class Constant {
    public static final String ADMIN="ADMIN";
    public static final String USER="USER";

    public class User{
        public static final String ACTIVE="ACTIVE";
    }
    public class Statistic{
        public static final String USER="USER";
        public static final String PRODUCT="PRODUCT";
        public static final String STATISTIC_BILL_90_DAYS="STATISTIC_BILL_90_DAYS";
        public static final String STATISTIC_BILL_6_MONTHS="STATISTIC_BILL_6_MONTHS";
        public static final String STATISTIC_BILL_3_YEARS="STATISTIC_BILL_3_YEARS";
        public static final String REVENUE="REVENUE";
        public static final int PRODUCT_STATUS_INACTIVE = 0;
    }
    public class PaymentMethod {
        public static final Long MOMO = 1L;
        public static final Long VNPAY = 2L;
        public static final Long COD = 5L;
    }
}
