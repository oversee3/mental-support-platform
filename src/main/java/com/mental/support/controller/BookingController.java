package com.mental.support.controller;

import com.mental.support.dao.BookingMapper;
import com.mental.support.entity.Booking;
import com.mental.support.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;
    @Autowired
    private BookingMapper bookingMapper;

    @PostMapping("/create")
    public Map<String, Object> createBooking(@RequestParam String sessionId,
                                             @RequestParam String slotTime,
                                             @RequestParam(required = false) String moodTag,
                                             @RequestParam(required = false) String message) {
        return bookingService.createBooking(sessionId, slotTime, moodTag, message);
    }

    @GetMapping("/my/{sessionId}")
    public Map<String, Object> getMyBookings(@PathVariable String sessionId) {
        return bookingService.getMyBookings(sessionId);
    }

    @GetMapping("/pending/{listenerId}")
    public Map<String, Object> getPendingBookings(@PathVariable String listenerId) {
        return bookingService.getPendingBookings(listenerId);
    }

    @GetMapping("/history/{listenerId}")
    public Map<String, Object> getHistoryBookings(@PathVariable String listenerId) {
        List<Booking> bookings = bookingMapper.findByListenerId(listenerId);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", bookings);
        return result;
    }

    @PutMapping("/confirm")
    public Map<String, Object> confirmBooking(@RequestParam String bookingId,
                                              @RequestParam String listenerId) {
        return bookingService.confirmBooking(bookingId, listenerId);
    }

    @DeleteMapping("/cancel/{bookingId}")
    public Map<String, Object> cancelBooking(@PathVariable String bookingId) {
        return bookingService.cancelBooking(bookingId);
    }

    @PutMapping("/reject")
    public Map<String, Object> rejectBooking(@RequestParam String bookingId,
                                             @RequestParam String listenerId) {
        return bookingService.rejectBooking(bookingId, listenerId);
    }

}