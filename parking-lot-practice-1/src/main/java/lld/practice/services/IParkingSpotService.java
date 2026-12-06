package lld.practice.services;

import lld.practice.models.EntryGate;
import lld.practice.models.ParkingSlot;
import lld.practice.models.Vehicle;

public interface IParkingSpotService {
    ParkingSlot parkVehicle(Vehicle v, EntryGate e) throws Exception;
    void releaseParkingSlot(ParkingSlot slot);
}
