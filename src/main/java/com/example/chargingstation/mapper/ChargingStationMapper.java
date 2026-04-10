package com.example.chargingstation.mapper;

import com.example.chargingstation.entity.ChargingStation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChargingStationMapper {
    
    @Select("SELECT * FROM charging_station WHERE id = #{id}")
    ChargingStation selectById(@Param("id") Long id);
    
    @Select("SELECT * FROM charging_station WHERE area_id = #{areaId}")
    List<ChargingStation> selectByAreaId(@Param("areaId") Long areaId);
    
    @Select("SELECT * FROM charging_station WHERE station_code = #{stationCode}")
    ChargingStation selectByStationCode(@Param("stationCode") String stationCode);
    
    @Select("SELECT * FROM charging_station WHERE status = 'NORMAL' AND available_slots > 0")
    List<ChargingStation> selectAvailableStations();
    
    @Select("SELECT * FROM charging_station WHERE status = 'NORMAL' AND available_slots > 0 AND area_id = #{areaId}")
    List<ChargingStation> selectAvailableStationsByAreaId(@Param("areaId") Long areaId);
    
    @Select("SELECT COUNT(*) FROM charging_station WHERE area_id = #{areaId} AND status = 'NORMAL'")
    Integer countStationsByAreaId(@Param("areaId") Long areaId);
    
    @Select("SELECT SUM(available_slots) FROM charging_station WHERE area_id = #{areaId} AND status = 'NORMAL'")
    Integer sumAvailableSlotsByAreaId(@Param("areaId") Long areaId);
    
    @Select("SELECT * FROM charging_station WHERE status = 'NORMAL' ORDER BY available_slots DESC LIMIT #{limit}")
    List<ChargingStation> selectTopAvailableStations(@Param("limit") Integer limit);
}