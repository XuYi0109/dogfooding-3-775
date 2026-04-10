package com.example.chargingstation.service;

import com.example.chargingstation.entity.Area;
import com.example.chargingstation.entity.ChargingStation;
import com.example.chargingstation.entity.RouteInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChargingStationInfoService {
    
    @Autowired
    private AreaService areaService;
    
    @Autowired
    private ChargingStationService chargingStationService;
    
    @Autowired
    private RouteInfoService routeInfoService;
    
    public AreaChargingInfo getAreaChargingInfo(Long areaId) {
        Area area = areaService.getAreaById(areaId);
        if (area == null) {
            return null;
        }
        
        ChargingStationService.ChargingStationOccupancyInfo occupancyInfo = 
            chargingStationService.getAreaOccupancyInfo(areaId);
        
        return new AreaChargingInfo(area, occupancyInfo);
    }
    
    public AreaChargingInfo getAreaChargingInfoByCode(String areaCode) {
        Area area = areaService.getAreaByCode(areaCode);
        if (area == null) {
            return null;
        }
        
        return getAreaChargingInfo(area.getId());
    }
    
    public RouteChargingInfo getRouteChargingInfo(Long fromAreaId, Long toAreaId) {
        Area fromArea = areaService.getAreaById(fromAreaId);
        Area toArea = areaService.getAreaById(toAreaId);
        
        if (fromArea == null || toArea == null) {
            return null;
        }
        
        RouteInfo routeInfo = routeInfoService.getFastestRoute(fromAreaId, toAreaId);
        ChargingStationService.ChargingStationOccupancyInfo fromOccupancy = 
            chargingStationService.getAreaOccupancyInfo(fromAreaId);
        ChargingStationService.ChargingStationOccupancyInfo toOccupancy = 
            chargingStationService.getAreaOccupancyInfo(toAreaId);
        
        return new RouteChargingInfo(fromArea, toArea, routeInfo, fromOccupancy, toOccupancy);
    }
    
    public Map<String, Object> getAreaComparisonInfo(List<Long> areaIds) {
        Map<String, Object> result = new HashMap<>();
        
        for (Long areaId : areaIds) {
            AreaChargingInfo info = getAreaChargingInfo(areaId);
            if (info != null) {
                result.put("area_" + areaId, info);
            }
        }
        
        return result;
    }
    
    public static class AreaChargingInfo {
        private Area area;
        private ChargingStationService.ChargingStationOccupancyInfo occupancyInfo;
        
        public AreaChargingInfo(Area area, ChargingStationService.ChargingStationOccupancyInfo occupancyInfo) {
            this.area = area;
            this.occupancyInfo = occupancyInfo;
        }
        
        public Area getArea() {
            return area;
        }
        
        public ChargingStationService.ChargingStationOccupancyInfo getOccupancyInfo() {
            return occupancyInfo;
        }
    }
    
    public static class RouteChargingInfo {
        private Area fromArea;
        private Area toArea;
        private RouteInfo routeInfo;
        private ChargingStationService.ChargingStationOccupancyInfo fromOccupancy;
        private ChargingStationService.ChargingStationOccupancyInfo toOccupancy;
        
        public RouteChargingInfo(Area fromArea, Area toArea, RouteInfo routeInfo, 
                               ChargingStationService.ChargingStationOccupancyInfo fromOccupancy, 
                               ChargingStationService.ChargingStationOccupancyInfo toOccupancy) {
            this.fromArea = fromArea;
            this.toArea = toArea;
            this.routeInfo = routeInfo;
            this.fromOccupancy = fromOccupancy;
            this.toOccupancy = toOccupancy;
        }
        
        public Area getFromArea() {
            return fromArea;
        }
        
        public Area getToArea() {
            return toArea;
        }
        
        public RouteInfo getRouteInfo() {
            return routeInfo;
        }
        
        public ChargingStationService.ChargingStationOccupancyInfo getFromOccupancy() {
            return fromOccupancy;
        }
        
        public ChargingStationService.ChargingStationOccupancyInfo getToOccupancy() {
            return toOccupancy;
        }
    }
}