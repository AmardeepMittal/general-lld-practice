package lld.practice.services;

import lld.practice.models.ParkingSlotType;
import lld.practice.models.PaymentType;

public interface IPaymentService {
    double getPrice(long hours, ParkingSlotType type);
    boolean processPayment(double payment, PaymentType paymentType);
}
