-- 插入区域测试数据
INSERT INTO area (area_name, area_code, latitude, longitude, radius) VALUES
('朝阳区', 'CYQ', 39.921470, 116.443108, 10.5),
('海淀区', 'HDQ', 39.959912, 116.298056, 12.3),
('东城区', 'DCQ', 39.928353, 116.416357, 8.7),
('西城区', 'XCQ', 39.915309, 116.365864, 9.2),
('丰台区', 'FTQ', 39.858427, 116.286964, 11.8);

-- 插入充电桩测试数据
INSERT INTO charging_station (station_name, station_code, area_id, address, latitude, longitude, total_slots, available_slots, power_type, status) VALUES
('朝阳充电站A', 'CY001', 1, '朝阳区建国门外大街1号', 39.908420, 116.447570, 20, 15, 'BOTH', 'NORMAL'),
('朝阳充电站B', 'CY002', 1, '朝阳区三里屯路2号', 39.933000, 116.454000, 15, 8, 'DC', 'NORMAL'),
('海淀充电站A', 'HD001', 2, '海淀区中关村大街3号', 39.983000, 116.316000, 30, 25, 'BOTH', 'NORMAL'),
('海淀充电站B', 'HD002', 2, '海淀区五道口4号', 39.996000, 116.337000, 25, 12, 'AC', 'NORMAL'),
('东城充电站A', 'DC001', 3, '东城区王府井大街5号', 39.914000, 116.417000, 18, 10, 'DC', 'NORMAL'),
('西城充电站A', 'XC001', 4, '西城区金融街6号', 39.913000, 116.362000, 22, 18, 'BOTH', 'NORMAL'),
('丰台充电站A', 'FT001', 5, '丰台区丽泽商务区7号', 39.866000, 116.322000, 16, 6, 'AC', 'NORMAL'),
('丰台充电站B', 'FT002', 5, '丰台区科技园区8号', 39.840000, 116.280000, 28, 20, 'DC', 'NORMAL');

-- 插入路程信息测试数据
INSERT INTO route_info (from_area_id, to_area_id, distance, estimated_time, route_type) VALUES
(1, 2, 15.5, 35, 'DRIVING'),
(1, 3, 8.2, 20, 'DRIVING'),
(1, 4, 10.1, 25, 'DRIVING'),
(1, 5, 18.3, 40, 'DRIVING'),
(2, 1, 15.5, 35, 'DRIVING'),
(2, 3, 12.8, 30, 'DRIVING'),
(2, 4, 11.2, 28, 'DRIVING'),
(2, 5, 14.7, 32, 'DRIVING'),
(3, 1, 8.2, 20, 'DRIVING'),
(3, 2, 12.8, 30, 'DRIVING'),
(3, 4, 5.3, 15, 'DRIVING'),
(3, 5, 16.9, 38, 'DRIVING'),
(4, 1, 10.1, 25, 'DRIVING'),
(4, 2, 11.2, 28, 'DRIVING'),
(4, 3, 5.3, 15, 'DRIVING'),
(4, 5, 13.5, 30, 'DRIVING'),
(5, 1, 18.3, 40, 'DRIVING'),
(5, 2, 14.7, 32, 'DRIVING'),
(5, 3, 16.9, 38, 'DRIVING'),
(5, 4, 13.5, 30, 'DRIVING');