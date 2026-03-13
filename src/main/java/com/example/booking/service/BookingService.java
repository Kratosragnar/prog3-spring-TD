package com.example.booking.service;

import com.example.booking.model.Booking;
import com.example.booking.model.BookingRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookingService {
    private final ConcurrentHashMap<Long, Booking> bookings = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }

    public List<Booking> createBookings(List<BookingRequest> bookingRequests) {
        List<Booking> createdBookings = new ArrayList<>();

        for (BookingRequest request : bookingRequests) {

            if (!isRoomAvailable(request.getRoomNumber(),
                    request.getCheckInDate(),
                    request.getCheckOutDate())) {
                throw new RoomNotAvailableException(
                        "Room " + request.getRoomNumber() + " is not available for the selected dates"
                );
            }


            Booking booking = new Booking(
                    idGenerator.getAndIncrement(),
                    request.getRoomNumber(),
                    request.getGuestName(),
                    request.getCheckInDate(),
                    request.getCheckOutDate()
            );

            bookings.put(booking.getId(), booking);
            createdBookings.add(booking);
        }

        return createdBookings;
    }

    private boolean isRoomAvailable(Integer roomNumber, LocalDate checkIn, LocalDate checkOut) {
        return bookings.values().stream()
                .filter(booking -> booking.getRoomNumber().equals(roomNumber))
                .noneMatch(booking -> datesOverlap(booking, checkIn, checkOut));
    }

    private boolean datesOverlap(Booking booking, LocalDate checkIn, LocalDate checkOut) {

        return !(checkOut.isBefore(booking.getCheckInDate()) ||
                checkIn.isAfter(booking.getCheckOutDate()));
    }


    public static class RoomNotAvailableException extends RuntimeException {
        public RoomNotAvailableException(String message) {
            super(message);
        }
    }
}