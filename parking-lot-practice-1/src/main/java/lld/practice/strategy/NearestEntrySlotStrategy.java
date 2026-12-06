package lld.practice.strategy;

import lld.practice.models.EntryGate;
import lld.practice.models.ParkingSlot;
import lld.practice.models.Vehicle;

import java.util.Comparator;
import java.util.Set;

public class NearestEntrySlotStrategy implements IParkingStrategy{

    @Override
    public ParkingSlot getParkingSlot(Set<ParkingSlot> slots, Vehicle v,EntryGate gate) throws Exception {
        ParkingSlot selectedSlot = slots.stream()
                .filter(ParkingSlot::isEmpty)
                .filter(parkingSlot -> parkingSlot.canFit(v.getVehicleType()))
                .min(Comparator.comparingInt(slot -> distance(slot, gate)))
                .orElse(null);
        if(selectedSlot == null)
            throw new Exception("No matching slot found");
        return selectedSlot;
    }

    private int distance(ParkingSlot slot, EntryGate gate){
        int horizontal = Math.abs(slot.X() - gate.x()) + Math.abs(slot.Y() - gate.y());
        int vertical = Math.abs(slot.floor() - gate.floor()) * 100;
        return  horizontal + vertical;
    }
}
