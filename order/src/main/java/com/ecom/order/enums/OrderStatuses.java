    package com.ecom.order.enums;

    import lombok.Getter;
    import lombok.RequiredArgsConstructor;

    @RequiredArgsConstructor
    @Getter
    public enum OrderStatuses
    {
        PENDING(0),
        ORDERED(1);

        private final int status;

        public static int returnStatus(String name)
        {
            return OrderStatuses.valueOf(name.toUpperCase()).status;
        }
    }
