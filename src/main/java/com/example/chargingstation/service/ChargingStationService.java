package com.example.chargingstation.service;

import com.example.chargingstation.entity.ChargingStation;
import com.example.chargingstation.mapper.ChargingStationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChargingStationService {
    
    @Autowired
    private ChargingStationMapper chargingStationMapper;
    
    public ChargingStation getStationById(Long id) {
        return chargingStationMapper.selectById(id);
    }
    
    public ChargingStation getStationByCode(String stationCode) {
        return chargingStationMapper.selectByStationCode(stationCode);
    }
    
    public List<ChargingStation> getStationsByAreaId(Long areaId) {
        return chargingStationMapper.selectByAreaId(areaId);
    }
    
    public List<ChargingStation> getAvailableStations() {
        return chargingStationMapper.selectAvailableStations();
    }
    
    public List<ChargingStation> getAvailableStationsByAreaId(Long areaId) {
        return chargingStationMapper.selectAvailableStationsByAreaId(areaId);
    }
    
    public List<ChargingStation> getTopAvailableStations(Integer limit) {
        return chargingStationMapper.selectTopAvailableStations(limit);
    }
    
    public Integer getStationCountByAreaId(Long areaId) {
        return chargingStationMapper.countStationsByAreaId(areaId);
    }
    
    public Integer getTotalAvailableSlotsByAreaId(Long areaId) {
        return chargingStationMapper.sumAvailableSlotsByAreaId(areaId);
    }
    
    public ChargingStationOccupancyInfo getAreaOccupancyInfo(Long areaId) {
        Integer totalStations = chargingStationMapper.countStationsByAreaId(areaId);
        Integer totalAvailableSlots = chargingStationMapper.sumAvailableSlotsByAreaId(areaId);
        
        List<ChargingStation> stations = chargingStationMapper.selectByAreaId(areaId);
        
        return new ChargingStationOccupancyInfo(areaId, totalStations, totalAvailableSlots, stations);
    }
    
    public static class ChargingStationOccupancyInfo {
        private Long areaId;
        private Integer totalStations;
        private Integer totalAvailableSlots;
        private List<ChargingStation> stations;
        
        public ChargingStationOccupancyInfo(Long areaId, Integer totalStations, Integer totalAvailableSlots, List<ChargingStation> stations) {
            this.areaId = areaId;
            this.totalStations = totalStations;
            this.totalAvailableSlots = totalAvailableSlots;
            this.stations = stations;
        }
        
        public Long getAreaId() {
            return areaId;
        }
        
        public Integer getTotalStations() {
            return totalStations;
        }
        
        public Integer getTotalAvailableSlots() {
            return totalAvailableSlots;
        }
        
        public List<ChargingStation> getStations() {
            return stations;
        }
    }
}