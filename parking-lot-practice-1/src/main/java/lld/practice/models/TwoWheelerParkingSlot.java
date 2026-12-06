package lld.practice.models;

public class TwoWheelerParkingSlot extends ParkingSlot{
    public TwoWheelerParkingSlot(String slotId, int x, int y, int floor) {
        super(slotId, x, y, floor);
    }

    @Override
    public ParkingSlotType getSlotType() {
        return ParkingSlotType.TWO_WHEELER_SLOT;
    }

    @Override
    public boolean canFit(VehicleType type) {
        return type == VehicleType.TWO_WHEELER;
    }
}
