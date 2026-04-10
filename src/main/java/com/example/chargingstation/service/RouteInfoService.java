package com.example.chargingstation.service;

import com.example.chargingstation.entity.RouteInfo;
import com.example.chargingstation.mapper.RouteInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteInfoService {
    
    @Autowired
    private RouteInfoMapper routeInfoMapper;
    
    public RouteInfo getRouteInfoById(Long id) {
        return routeInfoMapper.selectById(id);
    }
    
    public RouteInfo getRouteInfoByFromToArea(Long fromAreaId, Long toAreaId) {
        return routeInfoMapper.selectByFromToArea(fromAreaId, toAreaId);
    }
    
    public List<RouteInfo> getRoutesFromArea(Long fromAreaId) {
        return routeInfoMapper.selectByFromAreaId(fromAreaId);
    }
    
    public List<RouteInfo> getRoutesToArea(Long toAreaId) {
        return routeInfoMapper.selectByToAreaId(toAreaId);
    }
    
    public List<RouteInfo> getRoutesByType(String routeType) {
        return routeInfoMapper.selectByRouteType(routeType);
    }
    
    public List<RouteInfo> getRoutesWithAreaNames(Long fromAreaId) {
        return routeInfoMapper.selectRoutesWithAreaNames(fromAreaId);
    }
    
    public List<RouteInfo> getRoutesWithinDistance(Double maxDistance) {
        return routeInfoMapper.selectRoutesWithinDistance(maxDistance);
    }
    
    public RouteInfo getShortestRoute(Long fromAreaId, Long toAreaId) {
        RouteInfo route = routeInfoMapper.selectByFromToArea(fromAreaId, toAreaId);
        if (route != null) {
            return route;
        }
        
        List<RouteInfo> routes = routeInfoMapper.selectByFromAreaId(fromAreaId);
        return routes.stream()
                .filter(r -> r.getToAreaId().equals(toAreaId))
                .findFirst()
                .orElse(null);
    }
    
    public RouteInfo getFastestRoute(Long fromAreaId, Long toAreaId) {
        RouteInfo route = routeInfoMapper.selectByFromToArea(fromAreaId, toAreaId);
        if (route != null) {
            return route;
        }
        
        List<RouteInfo> routes = routeInfoMapper.selectByFromAreaId(fromAreaId);
        return routes.stream()
                .filter(r -> r.getToAreaId().equals(toAreaId))
                .min((r1, r2) -> r1.getEstimatedTime().compareTo(r2.getEstimatedTime()))
                .orElse(null);
    }
}