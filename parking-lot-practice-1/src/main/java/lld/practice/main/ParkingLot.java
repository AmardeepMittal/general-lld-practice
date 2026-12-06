package lld.practice.main;

import lld.practice.models.*;
import lld.practice.services.IParkingSpotService;
import lld.practice.services.IPaymentService;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ParkingLot {
    IParkingSpotService parkingService;
    IPaymentService paymentService;
    Map<String, Ticket> ticketMap;

    public ParkingLot(IParkingSpotService spotService, IPaymentService paymentService){
        parkingService = spotService;
        this.paymentService = paymentService;
        ticketMap = new HashMap<>();
    }

    public Ticket parkVehicle(Vehicle v, EntryGate gate) {
        try {
            //park the vehicle using parking service
            ParkingSlot slot = parkingService.parkVehicle(v, gate);

            //generate the ticket for the vehicle
            String ticketNumber = gate.gateId() + "-" + v.licensePlate.substring(0, 4);

            //store the ticket by the license plate number
            Ticket t = new Ticket(
                    ticketNumber,
                    slot,
                    v,
                    LocalDateTime.now());
            ticketMap.put(v.licensePlate, t);
            return  t;
        } catch (Exception ex){
            System.out.println("Exception occurred while parking the vehicle" + ex.getMessage());
        }
        return null;
    }

    public void releaseVehicle(Vehicle v, ExitGate gate, PaymentType paymentType){
        try{
            //get the ticket by license plate number
            Ticket ticket = ticketMap.get(v.licensePlate);

            //cal the total time vehicle was parked
            long totalMins = Duration.between(ticket.entryTime(), LocalDateTime.now()).toMinutes();
            long hours = Math.max(1, (totalMins + 59)/ 60);

            //cal total payment through payment service, based on total time and slot type
            double price = paymentService.getPrice(hours, ticket.slot().getSlotType());

            //process the payment via payment service passing amount and payment type
            paymentService.processPayment(price, paymentType);

            //release the parking slot
            parkingService.releaseParkingSlot(ticket.slot());

            //remove the ticket from map
            ticketMap.remove(v.licensePlate);
        } catch (Exception ex){
            System.out.println("Exception occurred while releasing the vehicle" + ex.getMessage());
        }
    }
}
