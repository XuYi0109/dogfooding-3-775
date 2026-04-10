package com.example.chargingstation.controller;

import com.example.chargingstation.entity.ApiResponse;
import com.example.chargingstation.entity.ChargingStation;
import com.example.chargingstation.service.ChargingStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stations")
public class ChargingStationController {
    
    @Autowired
    private ChargingStationService chargingStationService;
    
    @GetMapping("/{id}")
    public ApiResponse<ChargingStation> getStationById(@PathVariable Long id) {
        ChargingStation station = chargingStationService.getStationById(id);
        if (station != null) {
            return ApiResponse.success(station);
        } else {
            return ApiResponse.error(404, "充电桩不存在");
        }
    }
    
    @GetMapping("/code/{stationCode}")
    public ApiResponse<ChargingStation> getStationByCode(@PathVariable String stationCode) {
        ChargingStation station = chargingStationService.getStationByCode(stationCode);
        if (station != null) {
            return ApiResponse.success(station);
        } else {
            return ApiResponse.error(404, "充电桩不存在");
        }
    }
    
    @GetMapping("/area/{areaId}")
    public ApiResponse<List<ChargingStation>> getStationsByAreaId(@PathVariable Long areaId) {
        List<ChargingStation> stations = chargingStationService.getStationsByAreaId(areaId);
        return ApiResponse.success(stations);
    }
    
    @GetMapping("/available")
    public ApiResponse<List<ChargingStation>> getAvailableStations() {
        List<ChargingStation> stations = chargingStationService.getAvailableStations();
        return ApiResponse.success(stations);
    }
    
    @GetMapping("/available/area/{areaId}")
    public ApiResponse<List<ChargingStation>> getAvailableStationsByAreaId(@PathVariable Long areaId) {
        List<ChargingStation> stations = chargingStationService.getAvailableStationsByAreaId(areaId);
        return ApiResponse.success(stations);
    }
    
    @GetMapping("/top-available")
    public ApiResponse<List<ChargingStation>> getTopAvailableStations(@RequestParam(defaultValue = "10") Integer limit) {
        List<ChargingStation> stations = chargingStationService.getTopAvailableStations(limit);
        return ApiResponse.success(stations);
    }
    
    @GetMapping("/area/{areaId}/occupancy")
    public ApiResponse<ChargingStationService.ChargingStationOccupancyInfo> getAreaOccupancyInfo(@PathVariable Long areaId) {
        ChargingStationService.ChargingStationOccupancyInfo occupancyInfo = 
            chargingStationService.getAreaOccupancyInfo(areaId);
        if (occupancyInfo != null) {
            return ApiResponse.success(occupancyInfo);
        } else {
            return ApiResponse.error(404, "区域不存在或没有充电桩信息");
        }
    }
}