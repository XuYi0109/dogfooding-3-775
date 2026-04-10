package com.example.chargingstation.mapper;

import com.example.chargingstation.entity.RouteInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RouteInfoMapper {
    
    @Select("SELECT * FROM route_info WHERE id = #{id}")
    RouteInfo selectById(@Param("id") Long id);
    
    @Select("SELECT * FROM route_info WHERE from_area_id = #{fromAreaId} AND to_area_id = #{toAreaId}")
    RouteInfo selectByFromToArea(@Param("fromAreaId") Long fromAreaId, @Param("toAreaId") Long toAreaId);
    
    @Select("SELECT * FROM route_info WHERE from_area_id = #{fromAreaId}")
    List<RouteInfo> selectByFromAreaId(@Param("fromAreaId") Long fromAreaId);
    
    @Select("SELECT * FROM route_info WHERE to_area_id = #{toAreaId}")
    List<RouteInfo> selectByToAreaId(@Param("toAreaId") Long toAreaId);
    
    @Select("SELECT * FROM route_info WHERE route_type = #{routeType}")
    List<RouteInfo> selectByRouteType(@Param("routeType") String routeType);
    
    @Select("SELECT r.*, a1.area_name as from_area_name, a2.area_name as to_area_name " +
            "FROM route_info r " +
            "LEFT JOIN area a1 ON r.from_area_id = a1.id " +
            "LEFT JOIN area a2 ON r.to_area_id = a2.id " +
            "WHERE r.from_area_id = #{fromAreaId}")
    List<RouteInfo> selectRoutesWithAreaNames(@Param("fromAreaId") Long fromAreaId);
    
    @Select("SELECT * FROM route_info WHERE distance <= #{maxDistance} ORDER BY distance ASC")
    List<RouteInfo> selectRoutesWithinDistance(@Param("maxDistance") Double maxDistance);
}