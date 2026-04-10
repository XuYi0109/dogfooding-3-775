package com.example.chargingstation.controller;

import com.example.chargingstation.entity.ApiResponse;
import com.example.chargingstation.entity.Area;
import com.example.chargingstation.service.AreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/areas")
public class AreaController {
    
    @Autowired
    private AreaService areaService;
    
    @GetMapping("/{id}")
    public ApiResponse<Area> getAreaById(@PathVariable Long id) {
        Area area = areaService.getAreaById(id);
        if (area != null) {
            return ApiResponse.success(area);
        } else {
            return ApiResponse.error(404, "区域不存在");
        }
    }
    
    @GetMapping("/code/{areaCode}")
    public ApiResponse<Area> getAreaByCode(@PathVariable String areaCode) {
        Area area = areaService.getAreaByCode(areaCode);
        if (area != null) {
            return ApiResponse.success(area);
        } else {
            return ApiResponse.error(404, "区域不存在");
        }
    }
    
    @GetMapping
    public ApiResponse<List<Area>> getAllAreas() {
        List<Area> areas = areaService.getAllAreas();
        return ApiResponse.success(areas);
    }
    
    @GetMapping("/search")
    public ApiResponse<List<Area>> searchAreas(@RequestParam String keyword) {
        List<Area> areas = areaService.searchAreas(keyword);
        return ApiResponse.success(areas);
    }
    
    @GetMapping("/with-stations")
    public ApiResponse<List<Area>> getAreasWithStations() {
        List<Area> areas = areaService.getAreasWithStations();
        return ApiResponse.success(areas);
    }
}