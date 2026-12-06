package lld.practice.services;

import lld.practice.models.ParkingSlotType;
import lld.practice.models.PaymentType;

import java.util.Map;

public class PaymentServiceImpl implements  IPaymentService{
    Map<ParkingSlotType, Double> rateMap;

    public PaymentServiceImpl(Map<ParkingSlotType, Double> rateMap){
        this.rateMap = rateMap;
    }

    @Override
    public double getPrice(long hours, ParkingSlotType type) {
        double rate = rateMap.get(type);
        return hours * rate;
    }

    @Override
    public boolean processPayment(double payment, PaymentType paymentType) {
        //TODO
        //Integrate the payment gateway to process the payment.
        //you can also have a payment strategy by payment type, like if its cash, card etc
        return true;
    }
}
