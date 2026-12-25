package com.booking.ticketengine;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/seats")
public class TicketController {

    // Temporary in-memory seat storage (we will replace this with PostgreSQL in Stage 2)
    private final Map<String, String> seats = new LinkedHashMap<>();

    public TicketController() {
        seats.put("A1", "AVAILABLE");
        seats.put("A2", "AVAILABLE");
        seats.put("A3", "AVAILABLE");
        seats.put("A4", "AVAILABLE");
        seats.put("A5", "AVAILABLE");
    }

    // 1. View all seats: GET http://localhost:8081/seats
    @GetMapping
    public Map<String, String> getAllSeats() {
        return seats;
    }

    // 2. Book a seat: POST http://localhost:8081/seats/A1/book?user=Ameya
    @PostMapping("/{seatId}/book")
    public ResponseEntity<String> bookSeat(
            @PathVariable String seatId,
            @RequestParam(defaultValue = "Guest") String user) {

        if (!seats.containsKey(seatId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Seat " + seatId + " does not exist.");
        }

        if (!seats.get(seatId).equals("AVAILABLE")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Seat " + seatId + " is already booked!");
        }

        seats.put(seatId, "BOOKED by " + user);
        return ResponseEntity.ok("Success! Booked seat " + seatId + " for " + user);
    }
}