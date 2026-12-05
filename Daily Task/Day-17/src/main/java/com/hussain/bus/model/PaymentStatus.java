
package com.hussain.bus.model;

public sealed interface PaymentStatus
        permits Paid, Pending, Overdue {
}
