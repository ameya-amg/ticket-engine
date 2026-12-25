package com.booking.ticketengine;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TicketEngineApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketEngineApplication.class, args);
    }

    @Bean
    CommandLineRunner seedSeats(SeatRepository seatRepository) {
        return args -> {
            if (seatRepository.count() == 0) {
                seatRepository.save(new Seat("A1"));
                seatRepository.save(new Seat("A2"));
                seatRepository.save(new Seat("A3"));
                seatRepository.save(new Seat("A4"));
                seatRepository.save(new Seat("A5"));
            }
        };
    }
}