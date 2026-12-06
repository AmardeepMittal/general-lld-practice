package lld.practice.models;

public class FourWheelerParkingSlot extends ParkingSlot {
    public FourWheelerParkingSlot(String slotId, int x, int y, int floor) {
        super(slotId, x, y, floor);
    }

    @Override
    public ParkingSlotType getSlotType() {
        return ParkingSlotType.FOUR_WHEELER_SLOT;
    }

    @Override
    public boolean canFit(VehicleType type) {
        return type == VehicleType.FOUR_WHEELER;
    }
}
