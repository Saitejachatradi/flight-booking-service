package com.flight.bookingservice.kafka;

import com.flight.bookingservice.entity.Booking;
import com.flight.bookingservice.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingConsumer {

    private final BookingRepository bookingRepository;

    @KafkaListener(topics = "flight-booking", groupId = "booking-consumer-group", containerFactory = "kafkaListenerContainerFactory")
    public void consume(FlightBookingEvent event){
        try {
            log.info("Booking consumed: {}", event);

            Booking booking = Booking.builder()
                    .flightNumber(event.getFlightNumber())
                    .userId(event.getUserId())
                    .seatsBooked(event.getSeatsBooked())
                    .build();
            bookingRepository.save(booking);
            log.info("Booking saved: {}", booking);
        } catch (Exception e) {
            log.error("Error saving booking: ", e);
        }
    }

}
