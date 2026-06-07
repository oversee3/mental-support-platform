package com.mental.support.dao;

import com.mental.support.entity.Listener;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ListenerMapper {

    @Select("SELECT * FROM listener WHERE is_available = TRUE")
    List<Listener> findAvailableListeners();

    @Select("SELECT * FROM listener WHERE listener_id = #{listenerId}")
    Listener findByListenerId(String listenerId);

    @Update("UPDATE listener SET hours_completed = hours_completed + #{hours} WHERE listener_id = #{listenerId}")
    int addHours(@Param("listenerId") String listenerId, @Param("hours") int hours);
}