Parking Lot LLD:
- Design:
  - Parking strategy can only select a spot based on strategy logic, it should not park/reserve the spot.
    - A strategy should only select a spot. It should not park the vehicle.
      Why
      Single responsibility: a strategy answers "which spot?". Parking is a state change (reserve the spot, update counts, index the ticket), and that belongs to the lot.
      Reuse: a selection-only strategy has no side effects, so it can be tested alone, previewed ("where would it go?") or composed with other strategies.
      Consistency: the lot is the only place that mutates state. Mutation in two places means a new strategy can forget to update counters or the search index.
      Concurrency: one lock or atomic section in the lot covers select-then-reserve. A strategy that parks internally would need its own locking.
  - Parking lot 
      - parking lot is the only place where state of the parking lot can mutate, e.g. reserving the spot, removing the vehicle etc.  
        => strategy to get spot
        => strategy based on selection criteria checks with ParkingFloor to get the parking spot
        => Parking floor get the first empty parking spot for a given vehicle type
        => strategy returns that spot to parking lot
        => parking lot then gets the parking floor for that slot and asks to reserve/book the slot
        => parking lot then index the slot with ticket and vehicleNumber 
  
  - Parking floor should only know about the slots it has, and are they reserved or no. It doesn't even need to know which vehicle is parked in which slot, leave that to parking lot.
  - Parking floor should not need to know about the parking strategy, that is left up to the lot.

