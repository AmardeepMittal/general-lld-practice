package lld.practice.models;

public abstract class Vehicle {
    public String licensePlate;

    public Vehicle(String licensePlate){
        this.licensePlate = licensePlate;
    }

    public abstract VehicleType getVehicleType();
}
