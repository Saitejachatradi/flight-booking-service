package com.flight.bookingservice.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FlightBookingEvent {

    private String flightNumber;

    private String userId;

    private int seatsBooked;
}
