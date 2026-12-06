package lld.practice.models;

import java.time.LocalDateTime;

public record Ticket(String ticketNumber, ParkingSlot slot, Vehicle v, LocalDateTime entryTime) {
}
