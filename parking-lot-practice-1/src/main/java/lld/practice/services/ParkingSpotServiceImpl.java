package lld.practice.services;

import lld.practice.models.EntryGate;
import lld.practice.models.ParkingSlot;
import lld.practice.models.Vehicle;
import lld.practice.strategy.IParkingStrategy;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class ParkingSpotServiceImpl implements IParkingSpotService{

    private final Set<ParkingSlot> freeParkingSlots;
    private final Set<ParkingSlot> bookedParkingSlots;
    private final IParkingStrategy parkingStrategy;

    public ParkingSpotServiceImpl(List<ParkingSlot> slots, IParkingStrategy parkingStrategy){
        this.freeParkingSlots = new HashSet<>(slots);
        this.parkingStrategy = parkingStrategy;
        bookedParkingSlots = new HashSet<>();
    }

    @Override
    public ParkingSlot parkVehicle(Vehicle v, EntryGate e) throws Exception {
        try {
            while (true) {
                ParkingSlot slot = parkingStrategy.getParkingSlot(freeParkingSlots, v, e);

                boolean parked = slot.tryPark(v);
                if (parked) {
                    freeParkingSlots.remove(slot);
                    bookedParkingSlots.add(slot);
                    return slot;
                }
            }
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public void releaseParkingSlot(ParkingSlot slot) {
        Objects.requireNonNull(slot, "slot cannot be null");
        slot.releaseVehicle();
        freeParkingSlots.add(slot);
        bookedParkingSlots.remove(slot);
    }
}
