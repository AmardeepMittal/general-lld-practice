package lld.practice.strategy;

import lld.practice.models.EntryGate;
import lld.practice.models.ParkingSlot;
import lld.practice.models.Vehicle;

import java.util.Set;

public interface IParkingStrategy {
    ParkingSlot getParkingSlot(Set<ParkingSlot> slots, Vehicle v, EntryGate gate) throws Exception;
}
