package lld.practice.models;

public class FourWheeler extends Vehicle{
    public FourWheeler(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.FOUR_WHEELER;
    }
}
