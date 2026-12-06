package lld.practice.models;

public class TwoWheeler extends  Vehicle{
    public TwoWheeler(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.TWO_WHEELER;
    }
}
