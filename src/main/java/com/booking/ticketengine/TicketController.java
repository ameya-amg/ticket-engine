package com.booking.ticketengine;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/seats")
public class TicketController {

    private final SeatRepository seatRepository;

    // Spring automatically injects SeatRepository here (Dependency Injection!)
    public TicketController(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    @GetMapping
    public List<Seat> getAllSeats() {
        return seatRepository.findAll(Sort.by("id"));
    }

    @PostMapping("/{seatId}/book")
    @Transactional
    public ResponseEntity<String> bookSeat(
            @PathVariable String seatId,
            @RequestParam(defaultValue = "Guest") String user) {

        Optional<Seat> optionalSeat = seatRepository.findById(seatId);
        if (optionalSeat.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Seat " + seatId + " does not exist.");
        }

        Seat seat = optionalSeat.get();
        if (seat.isBooked()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Seat " + seatId + " is already booked!");
        }

        seat.setBooked(true);
        seat.setBookedBy(user);
        seatRepository.save(seat);

        return ResponseEntity.ok("Success! Booked seat " + seatId + " for " + user);
    }
}