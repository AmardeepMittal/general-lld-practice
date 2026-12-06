package lld.practice.models;

import java.util.concurrent.atomic.AtomicReference;

public abstract class ParkingSlot {
    private final String slotId;
    private final int x;
    private final int y;
    private final int floor;
    private final AtomicReference<Vehicle> vehicle = new AtomicReference<>();


    public ParkingSlot(String slotId, int x, int y, int floor){
        this.slotId = slotId;
        this.x = x;
        this.y = y;
        this.floor = floor;
    }

    public String getSlotId(){ return  slotId; }
    public int X(){ return  x; }
    public int Y(){ return  y; }
    public int floor() { return floor; }
    public abstract ParkingSlotType getSlotType();
    public boolean isEmpty(){ return  vehicle.get() == null; }

    public Vehicle getVehicle(){ return vehicle.get(); }

    public abstract boolean canFit(VehicleType type);

    public boolean tryPark(Vehicle v){
        return vehicle.compareAndSet(null, v);
    }

    public void releaseVehicle(){
        vehicle.set(null);
    }
}
