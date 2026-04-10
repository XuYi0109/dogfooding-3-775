package com.example.chargingstation.service;

import com.example.chargingstation.entity.Area;
import com.example.chargingstation.mapper.AreaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AreaService {
    
    @Autowired
    private AreaMapper areaMapper;
    
    public Area getAreaById(Long id) {
        return areaMapper.selectById(id);
    }
    
    public Area getAreaByCode(String areaCode) {
        return areaMapper.selectByAreaCode(areaCode);
    }
    
    public List<Area> getAllAreas() {
        return areaMapper.selectAll();
    }
    
    public List<Area> searchAreas(String keyword) {
        return areaMapper.selectByKeyword(keyword);
    }
    
    public List<Area> getAreasWithStations() {
        return areaMapper.selectAreasWithStations();
    }
    
    public boolean validateAreaId(Long areaId) {
        return areaMapper.selectById(areaId) != null;
    }
}