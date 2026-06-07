package com.mental.support.service.impl;

import com.mental.support.dao.BookingMapper;
import com.mental.support.dao.ListenerMapper;
import com.mental.support.dao.SessionMapper;
import com.mental.support.entity.Booking;
import com.mental.support.entity.Listener;
import com.mental.support.entity.Session;
import com.mental.support.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingMapper bookingMapper;

    @Autowired
    private ListenerMapper listenerMapper;

    @Autowired
    private SessionMapper sessionMapper;

    @Override
    public Map<String, Object> createBooking(String sessionId, String slotTimeStr, String moodTag, String message) {
        Map<String, Object> result = new HashMap<>();

        Session session = sessionMapper.findBySessionId(sessionId);
        if (session == null || !session.getIsActive()) {
            result.put("code", 404);
            result.put("message", "会话不存在或已结束");
            return result;
        }

        LocalDateTime slotTime;
        try {
            slotTime = LocalDateTime.parse(slotTimeStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            if (slotTime.isBefore(LocalDateTime.now())) {
                result.put("code", 400);
                result.put("message", "预约时间不能早于当前时间");
                return result;
            }
        } catch (Exception e) {
            result.put("code", 400);
            result.put("message", "时间格式错误");
            return result;
        }

        String bookingId = "BK" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();

        Booking booking = new Booking();
        booking.setBookingId(bookingId);
        booking.setSessionId(sessionId);
        booking.setSlotTime(slotTime);
        booking.setStatus("pending");
        booking.setMoodTag(moodTag);
        booking.setMessage(message);
        // 注意：不设置 listener_id，让所有倾听者都能看到

        int rows = bookingMapper.insert(booking);

        if (rows > 0) {
            result.put("code", 200);
            result.put("message", "预约已提交，等待倾听者确认");
            Map<String, Object> data = new HashMap<>();
            data.put("bookingId", bookingId);
            data.put("slotTime", slotTime);
            data.put("status", "pending");
            result.put("data", data);
        } else {
            result.put("code", 500);
            result.put("message", "预约失败");
        }
        return result;
    }

    @Override
    public Map<String, Object> getMyBookings(String sessionId) {
        Map<String, Object> result = new HashMap<>();
        List<Booking> bookings = bookingMapper.findBySessionId(sessionId);
        result.put("code", 200);
        result.put("data", bookings);
        return result;
    }

    @Override
    public Map<String, Object> getPendingBookings(String listenerId) {
        Map<String, Object> result = new HashMap<>();
        // 验证倾听者存在
        if (listenerMapper.findByListenerId(listenerId) == null) {
            result.put("code", 404);
            result.put("message", "倾听者不存在");
            return result;
        }
        // 查询所有待确认且未分配倾听者的预约
        List<Booking> bookings = bookingMapper.findPendingBookings();
        result.put("code", 200);
        result.put("data", bookings);
        return result;
    }

    @Override
    public Map<String, Object> confirmBooking(String bookingId, String listenerId) {
        Map<String, Object> result = new HashMap<>();

        Booking booking = bookingMapper.findByBookingId(bookingId);
        if (booking == null) {
            result.put("code", 404);
            result.put("message", "预约不存在");
            return result;
        }

        if (!"pending".equals(booking.getStatus())) {
            result.put("code", 400);
            result.put("message", "预约已被处理");
            return result;
        }

        // 检查是否已被其他倾听者抢走
        if (booking.getListenerId() != null) {
            result.put("code", 400);
            result.put("message", "该预约已被其他倾听者确认");
            return result;
        }

        // 分配倾听者并确认
        bookingMapper.assignListener(bookingId, listenerId);
        bookingMapper.updateStatus(bookingId, "confirmed");

        result.put("code", 200);
        result.put("message", "预约已确认");
        return result;
    }
    @Override
    public Map<String, Object> cancelBooking(String bookingId) {
        Map<String, Object> result = new HashMap<>();

        Booking booking = bookingMapper.findByBookingId(bookingId);
        if (booking == null) {
            result.put("code", 404);
            result.put("message", "预约不存在");
            return result;
        }

        if (!"pending".equals(booking.getStatus())) {
            result.put("code", 400);
            result.put("message", "只能取消待确认的预约");
            return result;
        }

        bookingMapper.updateStatus(bookingId, "cancelled");
        result.put("code", 200);
        result.put("message", "预约已取消");
        return result;
    }

    @Override
    public Map<String, Object> rejectBooking(String bookingId, String listenerId) {
        Map<String, Object> result = new HashMap<>();

        Booking booking = bookingMapper.findByBookingId(bookingId);
        if (booking == null) {
            result.put("code", 404);
            result.put("message", "预约不存在");
            return result;
        }

        if (!"pending".equals(booking.getStatus())) {
            result.put("code", 400);
            result.put("message", "预约已被处理，无法拒绝");
            return result;
        }

        // 软拒绝：只清空 listener_id，保持 pending 状态，让其他倾听者可以接
        bookingMapper.assignListener(bookingId, null);

        result.put("code", 200);
        result.put("message", "已拒绝，预约将重新进入待确认池");
        return result;
    }

}