package com.example.chargingstation.entity;

import java.time.LocalDateTime;

public class RouteInfo {
    private Long id;
    private Long fromAreaId;
    private Long toAreaId;
    private Double distance;
    private Integer estimatedTime;
    private String routeType;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;

    public RouteInfo() {}

    public RouteInfo(Long id, Long fromAreaId, Long toAreaId, Double distance, Integer estimatedTime, String routeType) {
        this.id = id;
        this.fromAreaId = fromAreaId;
        this.toAreaId = toAreaId;
        this.distance = distance;
        this.estimatedTime = estimatedTime;
        this.routeType = routeType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFromAreaId() {
        return fromAreaId;
    }

    public void setFromAreaId(Long fromAreaId) {
        this.fromAreaId = fromAreaId;
    }

    public Long getToAreaId() {
        return toAreaId;
    }

    public void setToAreaId(Long toAreaId) {
        this.toAreaId = toAreaId;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public Integer getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(Integer estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public String getRouteType() {
        return routeType;
    }

    public void setRouteType(String routeType) {
        this.routeType = routeType;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }

    public LocalDateTime getUpdatedTime() {
        return updatedTime;
    }

    public void setUpdatedTime(LocalDateTime updatedTime) {
        this.updatedTime = updatedTime;
    }

    @Override
    public String toString() {
        return "RouteInfo{" +
                "id=" + id +
                ", fromAreaId=" + fromAreaId +
                ", toAreaId=" + toAreaId +
                ", distance=" + distance +
                ", estimatedTime=" + estimatedTime +
                ", routeType='" + routeType + '\'' +
                ", createdTime=" + createdTime +
                ", updatedTime=" + updatedTime +
                '}';
    }
}