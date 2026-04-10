package com.example.chargingstation.controller;

import com.example.chargingstation.entity.ApiResponse;
import com.example.chargingstation.service.ChargingStationInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/charging-info")
public class ChargingStationInfoController {
    
    @Autowired
    private ChargingStationInfoService chargingStationInfoService;
    
    @GetMapping("/area/{areaId}")
    public ApiResponse<ChargingStationInfoService.AreaChargingInfo> getAreaChargingInfo(@PathVariable Long areaId) {
        ChargingStationInfoService.AreaChargingInfo info = chargingStationInfoService.getAreaChargingInfo(areaId);
        if (info != null) {
            return ApiResponse.success(info);
        } else {
            return ApiResponse.error(404, "区域不存在或没有充电桩信息");
        }
    }
    
    @GetMapping("/area/code/{areaCode}")
    public ApiResponse<ChargingStationInfoService.AreaChargingInfo> getAreaChargingInfoByCode(@PathVariable String areaCode) {
        ChargingStationInfoService.AreaChargingInfo info = chargingStationInfoService.getAreaChargingInfoByCode(areaCode);
        if (info != null) {
            return ApiResponse.success(info);
        } else {
            return ApiResponse.error(404, "区域不存在或没有充电桩信息");
        }
    }
    
    @GetMapping("/route/from/{fromAreaId}/to/{toAreaId}")
    public ApiResponse<ChargingStationInfoService.RouteChargingInfo> getRouteChargingInfo(@PathVariable Long fromAreaId, 
                                                                                         @PathVariable Long toAreaId) {
        ChargingStationInfoService.RouteChargingInfo info = chargingStationInfoService.getRouteChargingInfo(fromAreaId, toAreaId);
        if (info != null) {
            return ApiResponse.success(info);
        } else {
            return ApiResponse.error(404, "区域或路程信息不存在");
        }
    }
    
    @PostMapping("/area-comparison")
    public ApiResponse<Map<String, Object>> getAreaComparisonInfo(@RequestBody List<Long> areaIds) {
        if (areaIds == null || areaIds.isEmpty()) {
            return ApiResponse.error(400, "区域ID列表不能为空");
        }
        
        Map<String, Object> comparisonInfo = chargingStationInfoService.getAreaComparisonInfo(areaIds);
        return ApiResponse.success(comparisonInfo);
    }
    
    @GetMapping("/summary")
    public ApiResponse<Map<String, Object>> getSummaryInfo() {
        // 这里可以添加获取系统摘要信息的逻辑
        // 例如：总区域数、总充电桩数、可用充电位总数等
        return ApiResponse.success(null);
    }
}