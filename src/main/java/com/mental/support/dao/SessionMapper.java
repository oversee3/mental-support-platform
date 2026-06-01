package com.mental.support.dao;

import com.mental.support.entity.Session;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface SessionMapper {

    // 插入新会话
    @Insert("INSERT INTO anonymous_session (session_id, open_id, is_active, created_at) " +
            "VALUES (#{sessionId}, #{openId}, #{isActive}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Session session);

    // 根据sessionId查询
    @Select("SELECT * FROM anonymous_session WHERE session_id = #{sessionId}")
    Session findBySessionId(String sessionId);

    // 更新会话状态
    @Update("UPDATE anonymous_session SET is_active = #{isActive}, ended_at = #{endedAt} " +
            "WHERE session_id = #{sessionId}")
    int updateStatus(Session session);

    // 查询所有（测试用）
    @Select("SELECT * FROM anonymous_session")
    List<Session> findAll();
}