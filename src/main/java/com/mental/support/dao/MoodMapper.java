package com.mental.support.dao;

import com.mental.support.entity.MoodLog;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface MoodMapper {

    @Insert("INSERT INTO mood_log (session_id, mood_tag, intensity, created_at) " +
            "VALUES (#{sessionId}, #{moodTag}, #{intensity}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(MoodLog moodLog);

    @Select("SELECT * FROM mood_log WHERE session_id = #{sessionId} ORDER BY created_at DESC")
    List<MoodLog> findBySessionId(String sessionId);

    @Select("SELECT * FROM mood_log WHERE session_id = #{sessionId} AND DATE(created_at) = CURDATE()")
    MoodLog findTodayBySessionId(String sessionId);

    @Select("SELECT * FROM mood_log WHERE session_id = #{sessionId} AND DATE(created_at) = CURDATE() ORDER BY created_at DESC")
    List<MoodLog> findTodayListBySessionId(String sessionId);
}