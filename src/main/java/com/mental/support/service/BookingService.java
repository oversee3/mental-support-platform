package com.mental.support.service;

import java.util.Map;

public interface BookingService {
    Map<String, Object> createBooking(String sessionId, String slotTime, String moodTag, String message);
    Map<String, Object> getMyBookings(String sessionId);
    Map<String, Object> getPendingBookings(String listenerId);
    Map<String, Object> confirmBooking(String bookingId, String listenerId);
    Map<String, Object> cancelBooking(String bookingId);
    Map<String, Object> rejectBooking(String bookingId, String listenerId);
}