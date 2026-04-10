package com.example.chargingstation.mapper;

import com.example.chargingstation.entity.Area;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AreaMapper {
    
    @Select("SELECT * FROM area WHERE id = #{id}")
    Area selectById(@Param("id") Long id);
    
    @Select("SELECT * FROM area WHERE area_code = #{areaCode}")
    Area selectByAreaCode(@Param("areaCode") String areaCode);
    
    @Select("SELECT * FROM area")
    List<Area> selectAll();
    
    @Select("SELECT * FROM area WHERE area_name LIKE CONCAT('%', #{keyword}, '%')")
    List<Area> selectByKeyword(@Param("keyword") String keyword);
    
    @Select("SELECT * FROM area WHERE id IN (SELECT DISTINCT area_id FROM charging_station)")
    List<Area> selectAreasWithStations();
}