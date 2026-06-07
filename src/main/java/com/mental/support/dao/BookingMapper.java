package com.mental.support.dao;

import com.mental.support.entity.Booking;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface BookingMapper {

    @Insert("INSERT INTO booking (booking_id, session_id, listener_id, slot_time, status, mood_tag, message) " +
            "VALUES (#{bookingId}, #{sessionId}, #{listenerId}, #{slotTime}, #{status}, #{moodTag}, #{message})")
    int insert(Booking booking);

    @Select("SELECT * FROM booking WHERE booking_id = #{bookingId}")
    Booking findByBookingId(String bookingId);

    @Select("SELECT * FROM booking WHERE session_id = #{sessionId} ORDER BY created_at DESC")
    List<Booking> findBySessionId(String sessionId);

//    @Select("SELECT * FROM booking WHERE listener_id = #{listenerId} AND status = 'pending' ORDER BY created_at DESC")
//    List<Booking> findPendingByListenerId(String listenerId);

    @Select("SELECT * FROM booking WHERE listener_id = #{listenerId} ORDER BY created_at DESC")
    List<Booking> findByListenerId(String listenerId);

    // 新增：查询所有待确认且未分配倾听者的预约
    @Select("SELECT * FROM booking WHERE listener_id IS NULL AND status = 'pending' ORDER BY created_at DESC")
    List<Booking> findPendingBookings();

    @Update("UPDATE booking SET status = #{status} WHERE booking_id = #{bookingId}")
    int updateStatus(@Param("bookingId") String bookingId, @Param("status") String status);

    @Update("UPDATE booking SET listener_id = #{listenerId} WHERE booking_id = #{bookingId}")
    int assignListener(@Param("bookingId") String bookingId, @Param("listenerId") String listenerId);
}