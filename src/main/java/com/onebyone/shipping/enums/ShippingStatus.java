package com.onebyone.shipping.enums;

public enum ShippingStatus {
    // sebelum di kirim
    PENDING, PROCESSING, READY_TO_SHIP,

    // proses pengiriman
    IN_TRANSIT, OUT_OF_DELIVERY, ON_HOLD,
    
    // selesai atau gagal
    DELIVERED, FAILED_ATTEMPT,
    RETURN_TO_SENDER, CANCELLED;
}
