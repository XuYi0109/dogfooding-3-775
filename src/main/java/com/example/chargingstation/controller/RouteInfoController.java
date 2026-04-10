package com.example.chargingstation.controller;

import com.example.chargingstation.entity.ApiResponse;
import com.example.chargingstation.entity.RouteInfo;
import com.example.chargingstation.service.RouteInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/routes")
public class RouteInfoController {
    
    @Autowired
    private RouteInfoService routeInfoService;
    
    @GetMapping("/{id}")
    public ApiResponse<RouteInfo> getRouteInfoById(@PathVariable Long id) {
        RouteInfo routeInfo = routeInfoService.getRouteInfoById(id);
        if (routeInfo != null) {
            return ApiResponse.success(routeInfo);
        } else {
            return ApiResponse.error(404, "路程信息不存在");
        }
    }
    
    @GetMapping("/from/{fromAreaId}/to/{toAreaId}")
    public ApiResponse<RouteInfo> getRouteInfoByFromToArea(@PathVariable Long fromAreaId, 
                                                          @PathVariable Long toAreaId) {
        RouteInfo routeInfo = routeInfoService.getRouteInfoByFromToArea(fromAreaId, toAreaId);
        if (routeInfo != null) {
            return ApiResponse.success(routeInfo);
        } else {
            return ApiResponse.error(404, "路程信息不存在");
        }
    }
    
    @GetMapping("/from/{fromAreaId}")
    public ApiResponse<List<RouteInfo>> getRoutesFromArea(@PathVariable Long fromAreaId) {
        List<RouteInfo> routes = routeInfoService.getRoutesFromArea(fromAreaId);
        return ApiResponse.success(routes);
    }
    
    @GetMapping("/to/{toAreaId}")
    public ApiResponse<List<RouteInfo>> getRoutesToArea(@PathVariable Long toAreaId) {
        List<RouteInfo> routes = routeInfoService.getRoutesToArea(toAreaId);
        return ApiResponse.success(routes);
    }
    
    @GetMapping("/type/{routeType}")
    public ApiResponse<List<RouteInfo>> getRoutesByType(@PathVariable String routeType) {
        List<RouteInfo> routes = routeInfoService.getRoutesByType(routeType);
        return ApiResponse.success(routes);
    }
    
    @GetMapping("/from/{fromAreaId}/with-names")
    public ApiResponse<List<RouteInfo>> getRoutesWithAreaNames(@PathVariable Long fromAreaId) {
        List<RouteInfo> routes = routeInfoService.getRoutesWithAreaNames(fromAreaId);
        return ApiResponse.success(routes);
    }
    
    @GetMapping("/within-distance")
    public ApiResponse<List<RouteInfo>> getRoutesWithinDistance(@RequestParam Double maxDistance) {
        List<RouteInfo> routes = routeInfoService.getRoutesWithinDistance(maxDistance);
        return ApiResponse.success(routes);
    }
    
    @GetMapping("/from/{fromAreaId}/to/{toAreaId}/shortest")
    public ApiResponse<RouteInfo> getShortestRoute(@PathVariable Long fromAreaId, 
                                                  @PathVariable Long toAreaId) {
        RouteInfo routeInfo = routeInfoService.getShortestRoute(fromAreaId, toAreaId);
        if (routeInfo != null) {
            return ApiResponse.success(routeInfo);
        } else {
            return ApiResponse.error(404, "路程信息不存在");
        }
    }
    
    @GetMapping("/from/{fromAreaId}/to/{toAreaId}/fastest")
    public ApiResponse<RouteInfo> getFastestRoute(@PathVariable Long fromAreaId, 
                                                 @PathVariable Long toAreaId) {
        RouteInfo routeInfo = routeInfoService.getFastestRoute(fromAreaId, toAreaId);
        if (routeInfo != null) {
            return ApiResponse.success(routeInfo);
        } else {
            return ApiResponse.error(404, "路程信息不存在");
        }
    }
}