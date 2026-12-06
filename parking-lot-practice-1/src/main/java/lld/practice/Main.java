package lld.practice;

import lld.practice.main.ParkingLot;
import lld.practice.models.*;
import lld.practice.services.ParkingSpotServiceImpl;
import lld.practice.services.PaymentServiceImpl;
import lld.practice.strategy.IParkingStrategy;
import lld.practice.strategy.NearestEntrySlotStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }

        TwoWheelerParkingSlot slot1 = new TwoWheelerParkingSlot("TW-001", 0, 1, 0);
        TwoWheelerParkingSlot slot2 = new TwoWheelerParkingSlot("TW-002", 0, 2, 0);
        TwoWheelerParkingSlot slot3 = new TwoWheelerParkingSlot("TW-003", 0, 3, 0);
        TwoWheelerParkingSlot slot4 = new TwoWheelerParkingSlot("TW-004", 1, 2, 1);
        TwoWheelerParkingSlot slot5 = new TwoWheelerParkingSlot("TW-005", 1, 3, 1);
        TwoWheelerParkingSlot slot6 = new TwoWheelerParkingSlot("TW-006", 1, 4, 1);
        TwoWheelerParkingSlot slot7 = new TwoWheelerParkingSlot("TW-007", 2, 1, 2);
        TwoWheelerParkingSlot slot8 = new TwoWheelerParkingSlot("TW-008", 2, 3, 2);

        FourWheelerParkingSlot slot11 = new FourWheelerParkingSlot("FW-001", 0, 11, 0);
        TwoWheelerParkingSlot slot12 = new TwoWheelerParkingSlot("FW-001", 0, 12, 0);
        TwoWheelerParkingSlot slot13 = new TwoWheelerParkingSlot("FW-001", 0, 13, 0);
        TwoWheelerParkingSlot slot14 = new TwoWheelerParkingSlot("FW-001", 1, 12, 1);
        TwoWheelerParkingSlot slot15 = new TwoWheelerParkingSlot("FW-001", 1, 13, 1);
        TwoWheelerParkingSlot slot16 = new TwoWheelerParkingSlot("FW-001", 1, 14, 1);
        TwoWheelerParkingSlot slot17 = new TwoWheelerParkingSlot("FW-001", 2, 11, 2);
        TwoWheelerParkingSlot slot18 = new TwoWheelerParkingSlot("FW-001", 2, 13, 2);
        List<ParkingSlot> parkingSlots = new ArrayList<>();
        parkingSlots.add(slot1);
        parkingSlots.add(slot2);
        parkingSlots.add(slot3);
        parkingSlots.add(slot4);
        parkingSlots.add(slot5);
        parkingSlots.add(slot6);
        parkingSlots.add(slot7);
        parkingSlots.add(slot8);
        parkingSlots.add(slot11);
        parkingSlots.add(slot12);
        parkingSlots.add(slot13);
        parkingSlots.add(slot14);
        parkingSlots.add(slot15);
        parkingSlots.add(slot16);
        parkingSlots.add(slot17);
        parkingSlots.add(slot18);
        IParkingStrategy nearestEntrySlotStrategy = new NearestEntrySlotStrategy();
        ParkingSpotServiceImpl parkingSpotService = new ParkingSpotServiceImpl(parkingSlots, nearestEntrySlotStrategy);

        Map<ParkingSlotType, Double> rateMap = new HashMap<>();

        rateMap.put(ParkingSlotType.TWO_WHEELER_SLOT, 2.0);
        rateMap.put(ParkingSlotType.FOUR_WHEELER_SLOT, 5.0);


        ParkingLot parkingLot = new ParkingLot(parkingSpotService, new PaymentServiceImpl(rateMap));
        Vehicle v = new FourWheeler("C76-GPM");
        EntryGate entry = new EntryGate("Entry-001", 0, 10, 0);
        Ticket t = parkingLot.parkVehicle(v,entry);
        parkingLot.releaseVehicle(v, new ExitGate("Exit-001", 0,24, 0), PaymentType.CREDIT_CARD);
    }
}