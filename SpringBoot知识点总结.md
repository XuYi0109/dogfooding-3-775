# Spring Boot 充电站管理系统 - 知识点总结

## 一、项目概述

这是一个基于 Spring Boot 2.7.0 开发的**充电站管理系统**，提供了充电站信息查询、区域管理、路程信息等功能。

### 项目业务功能
- 区域管理：管理不同区域信息
- 充电站管理：查询充电站状态、可用充电位等
- 路程信息：区域间的距离和预计时间

---

## 二、项目结构解析

```
src/main/java/com/example/chargingstation/
├── ChargingStationApplication.java  # 启动类
├── config/                          # 配置类
│   └── GsonConfig.java
├── controller/                      # 控制器层（接收HTTP请求）
│   ├── AreaController.java
│   ├── ChargingStationController.java
│   ├── ChargingStationInfoController.java
│   ├── RouteInfoController.java
│   └── GlobalExceptionHandler.java
├── service/                         # 服务层（业务逻辑）
│   ├── AreaService.java
│   ├── ChargingStationService.java
│   ├── ChargingStationInfoService.java
│   └── RouteInfoService.java
├── mapper/                          # 数据访问层（MyBatis）
│   ├── AreaMapper.java
│   ├── ChargingStationMapper.java
│   └── RouteInfoMapper.java
└── entity/                          # 实体类（数据模型）
    ├── ApiResponse.java
    ├── Area.java
    ├── ChargingStation.java
    └── RouteInfo.java

src/main/resources/
├── application.yml                  # 主配置文件
├── application-test.yml             # 测试环境配置
├── schema.sql                       # 数据库表结构
├── data.sql                         # 初始测试数据
└── mapper/                          # MyBatis XML映射文件
    ├── AreaMapper.xml
    ├── ChargingStationMapper.xml
    └── RouteInfoMapper.xml
```

### 三层架构说明

```
┌─────────────────────────────────────────────────────────┐
│                    Controller 层                         │
│              (接收请求、返回响应)                         │
└─────────────────────┬───────────────────────────────────┘
                      │ 调用
                      ▼
┌─────────────────────────────────────────────────────────┐
│                     Service 层                           │
│              (业务逻辑处理)                              │
└─────────────────────┬───────────────────────────────────┘
                      │ 调用
                      ▼
┌─────────────────────────────────────────────────────────┐
│                     Mapper 层                            │
│              (数据库访问)                                │
└─────────────────────────────────────────────────────────┘
```

---

## 三、核心知识点详解

### 1. Spring Boot 启动类

**文件**: [ChargingStationApplication.java](src/main/java/com/example/chargingstation/ChargingStationApplication.java)

```java
@SpringBootApplication
public class ChargingStationApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChargingStationApplication.class, args);
    }
}
```

**知识点**:
- `@SpringBootApplication`: 组合注解，包含：
  - `@Configuration`: 标识为配置类
  - `@EnableAutoConfiguration`: 启用自动配置
  - `@ComponentScan`: 自动扫描组件
- `SpringApplication.run()`: 启动 Spring Boot 应用

---

### 2. Maven 依赖管理 (pom.xml)

**文件**: [pom.xml](pom.xml)

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>2.7.0</version>
</parent>
```

**核心依赖说明**:

| 依赖 | 作用 |
|------|------|
| `spring-boot-starter-web` | 提供 Web 开发支持，内置 Tomcat |
| `spring-boot-starter-data-jdbc` | 提供 JDBC 支持 |
| `mybatis-spring-boot-starter` | 整合 MyBatis 框架 |
| `mysql-connector-java` | MySQL 数据库驱动 |
| `lombok` | 简化 Java 代码（getter/setter） |
| `gson` | Google 的 JSON 处理库 |

**Starter 机制**: Spring Boot 提供各种 starter，自动引入相关依赖，简化配置。

---

### 3. 配置文件 (application.yml)

**文件**: [application.yml](src/main/resources/application.yml)

```yaml
server:
  port: 8080                    # 服务端口
  servlet:
    context-path: /api          # 应用上下文路径

spring:
  datasource:                   # 数据源配置
    url: jdbc:mysql://localhost:3306/charging_station_db
    username: root
    password: xuyi2633
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis:                        # MyBatis 配置
  mapper-locations: classpath:mapper/*.xml
  type-aliases-package: com.example.chargingstation.entity
  configuration:
    map-underscore-to-camel-case: true  # 下划线转驼峰
```

**知识点**:
- YAML 格式：层级清晰，比 properties 更易读
- `context-path`: 所有接口URL前缀，如 `/api/stations/1`
- `map-underscore-to-camel-case`: 数据库字段 `station_name` 自动映射到 `stationName`

---

### 4. 实体类 (Entity)

#### 4.1 普通实体类

**文件**: [ChargingStation.java](src/main/java/com/example/chargingstation/entity/ChargingStation.java)

```java
public class ChargingStation {
    private Long id;
    private String stationName;
    private String stationCode;
    private Long areaId;
    private String address;
    private Double latitude;
    private Double longitude;
    private Integer totalSlots;
    private Integer availableSlots;
    private String powerType;
    private String status;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;

    // 构造方法
    public ChargingStation() {}
    
    // Getter 和 Setter 方法
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    // ... 其他 getter/setter
}
```

**知识点**:
- 实体类对应数据库表，字段对应表列
- 必须有无参构造方法
- `LocalDateTime`: Java 8 时间类型，对应数据库 `DATETIME`

#### 4.2 泛型响应类

**文件**: [ApiResponse.java](src/main/java/com/example/chargingstation/entity/ApiResponse.java)

```java
public class ApiResponse<T> {          // 泛型类
    private int code;
    private String message;
    private T data;                     // 泛型数据
    private long timestamp;

    // 静态工厂方法
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(200, "Success", data);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(500, message, null);
    }
}
```

**知识点**:
- **泛型 `<T>`**: 可以存放任意类型的数据
- **静态工厂方法**: 通过类名直接调用创建对象
- **统一响应格式**: 所有接口返回相同结构，便于前端处理

```json
{
    "code": 200,
    "message": "Success",
    "data": { ... },
    "timestamp": 1712345678901
}
```

---

### 5. Controller 层（控制器）

**文件**: [ChargingStationController.java](src/main/java/com/example/chargingstation/controller/ChargingStationController.java)

```java
@RestController                     // 标识为 RESTful 控制器
@RequestMapping("/stations")        // 类级别路径映射
public class ChargingStationController {
    
    @Autowired                      // 依赖注入
    private ChargingStationService chargingStationService;
    
    @GetMapping("/{id}")             // GET 请求映射
    public ApiResponse<ChargingStation> getStationById(@PathVariable Long id) {
        ChargingStation station = chargingStationService.getStationById(id);
        if (station != null) {
            return ApiResponse.success(station);
        } else {
            return ApiResponse.error(404, "充电桩不存在");
        }
    }
    
    @GetMapping("/available")
    public ApiResponse<List<ChargingStation>> getAvailableStations() {
        List<ChargingStation> stations = chargingStationService.getAvailableStations();
        return ApiResponse.success(stations);
    }
    
    @GetMapping("/top-available")
    public ApiResponse<List<ChargingStation>> getTopAvailableStations(
            @RequestParam(defaultValue = "10") Integer limit) {
        List<ChargingStation> stations = chargingStationService.getTopAvailableStations(limit);
        return ApiResponse.success(stations);
    }
}
```

**核心注解说明**:

| 注解 | 作用 | 示例 |
|------|------|------|
| `@RestController` | 标识为 REST 控制器，返回 JSON | 类上 |
| `@RequestMapping` | 定义基础 URL 路径 | `/stations` |
| `@GetMapping` | 处理 GET 请求 | `/stations/{id}` |
| `@PostMapping` | 处理 POST 请求 | 创建资源 |
| `@PutMapping` | 处理 PUT 请求 | 更新资源 |
| `@DeleteMapping` | 处理 DELETE 请求 | 删除资源 |
| `@PathVariable` | 获取 URL 路径参数 | `{id}` → `id` |
| `@RequestParam` | 获取查询参数 | `?limit=10` |
| `@Autowired` | 依赖注入 | 注入 Service |

**URL 示例**:
- `GET /api/stations/1` - 获取ID为1的充电站
- `GET /api/stations/area/1` - 获取区域1的所有充电站
- `GET /api/stations/available` - 获取所有可用充电站
- `GET /api/stations/top-available?limit=5` - 获取可用充电位最多的5个充电站

---

### 6. Service 层（服务层）

**文件**: [ChargingStationService.java](src/main/java/com/example/chargingstation/service/ChargingStationService.java)

```java
@Service                            // 标识为服务层组件
public class ChargingStationService {
    
    @Autowired
    private ChargingStationMapper chargingStationMapper;
    
    public ChargingStation getStationById(Long id) {
        return chargingStationMapper.selectById(id);
    }
    
    public List<ChargingStation> getAvailableStations() {
        return chargingStationMapper.selectAvailableStations();
    }
    
    public ChargingStationOccupancyInfo getAreaOccupancyInfo(Long areaId) {
        Integer totalStations = chargingStationMapper.countStationsByAreaId(areaId);
        Integer totalAvailableSlots = chargingStationMapper.sumAvailableSlotsByAreaId(areaId);
        List<ChargingStation> stations = chargingStationMapper.selectByAreaId(areaId);
        
        return new ChargingStationOccupancyInfo(areaId, totalStations, totalAvailableSlots, stations);
    }
    
    // 内部类：封装区域占用信息
    public static class ChargingStationOccupancyInfo {
        private Long areaId;
        private Integer totalStations;
        private Integer totalAvailableSlots;
        private List<ChargingStation> stations;
        
        // 构造方法和 getter...
    }
}
```

**知识点**:
- `@Service`: 标识为业务服务组件，会被 Spring 容器管理
- **业务逻辑封装**: Service 层负责业务处理，Controller 只负责接收请求
- **内部类**: 用于封装复杂返回数据

---

### 7. Mapper 层（数据访问层）

#### 7.1 Mapper 接口

**文件**: [ChargingStationMapper.java](src/main/java/com/example/chargingstation/mapper/ChargingStationMapper.java)

```java
@Mapper                              // 标识为 MyBatis Mapper
public interface ChargingStationMapper {
    
    @Select("SELECT * FROM charging_station WHERE id = #{id}")
    ChargingStation selectById(@Param("id") Long id);
    
    @Select("SELECT * FROM charging_station WHERE area_id = #{areaId}")
    List<ChargingStation> selectByAreaId(@Param("areaId") Long areaId);
    
    @Select("SELECT * FROM charging_station WHERE status = 'NORMAL' AND available_slots > 0")
    List<ChargingStation> selectAvailableStations();
    
    @Select("SELECT COUNT(*) FROM charging_station WHERE area_id = #{areaId}")
    Integer countStationsByAreaId(@Param("areaId") Long areaId);
    
    @Select("SELECT SUM(available_slots) FROM charging_station WHERE area_id = #{areaId}")
    Integer sumAvailableSlotsByAreaId(@Param("areaId") Long areaId);
}
```

**注解说明**:
| 注解 | 作用 |
|------|------|
| `@Mapper` | 标识为 MyBatis Mapper 接口 |
| `@Select` | 定义 SELECT 查询 |
| `@Insert` | 定义 INSERT 语句 |
| `@Update` | 定义 UPDATE 语句 |
| `@Delete` | 定义 DELETE 语句 |
| `@Param` | 命名参数，对应 SQL 中的 `#{参数名}` |

#### 7.2 XML 映射文件

**文件**: [ChargingStationMapper.xml](src/main/resources/mapper/ChargingStationMapper.xml)

```xml
<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" 
    "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="com.example.chargingstation.mapper.ChargingStationMapper">
    
    <resultMap id="ChargingStationResultMap" type="ChargingStation">
        <id column="id" property="id" />
        <result column="station_name" property="stationName" />
        <result column="available_slots" property="availableSlots" />
        <!-- 更多映射... -->
    </resultMap>
    
</mapper>
```

**知识点**:
- `namespace`: 对应 Mapper 接口的全限定名
- `resultMap`: 定义数据库列到 Java 属性的映射
- XML 方式适合复杂 SQL，注解方式适合简单 SQL

---

### 8. 全局异常处理

**文件**: [GlobalExceptionHandler.java](src/main/java/com/example/chargingstation/controller/GlobalExceptionHandler.java)

```java
@RestControllerAdvice                // 全局控制器增强
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)           // 处理所有异常
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<Object> handleException(Exception e) {
        return ApiResponse.error("服务器内部错误: " + e.getMessage());
    }
    
    @ExceptionHandler(DataAccessException.class)  // 处理数据库异常
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<Object> handleDataAccessException(DataAccessException e) {
        return ApiResponse.error("数据库访问错误: " + e.getMessage());
    }
    
    @ExceptionHandler(IllegalArgumentException.class)  // 处理参数异常
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Object> handleIllegalArgumentException(IllegalArgumentException e) {
        return ApiResponse.error("参数错误: " + e.getMessage());
    }
}
```

**知识点**:
- `@RestControllerAdvice`: 全局异常处理器，捕获所有 Controller 抛出的异常
- `@ExceptionHandler`: 指定处理的异常类型
- `@ResponseStatus`: 设置 HTTP 响应状态码
- **统一异常处理**: 避免在每个 Controller 中重复写 try-catch

---

### 9. 配置类

**文件**: [GsonConfig.java](src/main/java/com/example/chargingstation/config/GsonConfig.java)

```java
@Configuration                       // 标识为配置类
public class GsonConfig {
    
    @Bean                            // 声明为 Spring Bean
    public Gson gson() {
        return new GsonBuilder()
                .setDateFormat("yyyy-MM-dd HH:mm:ss")
                .serializeNulls()
                .setPrettyPrinting()
                .create();
    }
}
```

**知识点**:
- `@Configuration`: 标识为配置类，相当于 XML 配置文件
- `@Bean`: 将方法返回的对象注册为 Spring 容器管理的 Bean
- **Bean**: Spring 容器管理的对象，可以通过 `@Autowired` 注入

---

### 10. 数据库设计

**文件**: [schema.sql](src/main/resources/schema.sql)

```sql
-- 区域表
CREATE TABLE area (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    area_name VARCHAR(100) NOT NULL,
    area_code VARCHAR(20) NOT NULL UNIQUE,
    latitude DECIMAL(10, 6),
    longitude DECIMAL(10, 6),
    radius DECIMAL(8, 2),
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 充电站表
CREATE TABLE charging_station (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    station_name VARCHAR(100) NOT NULL,
    station_code VARCHAR(20) NOT NULL UNIQUE,
    area_id BIGINT NOT NULL,
    address VARCHAR(200),
    total_slots INT DEFAULT 0,
    available_slots INT DEFAULT 0,
    power_type ENUM('AC', 'DC', 'BOTH'),
    status ENUM('NORMAL', 'MAINTENANCE', 'CLOSED'),
    FOREIGN KEY (area_id) REFERENCES area(id)
);
```

**知识点**:
- `AUTO_INCREMENT`: 自增主键
- `FOREIGN KEY`: 外键约束，关联其他表
- `ENUM`: 枚举类型，限制字段取值
- `ON UPDATE CURRENT_TIMESTAMP`: 更新时自动更新时间

---

## 四、常用注解速查表

| 注解 | 位置 | 作用 |
|------|------|------|
| `@SpringBootApplication` | 启动类 | 启动 Spring Boot 应用 |
| `@RestController` | 控制器类 | REST 控制器，返回 JSON |
| `@RequestMapping` | 类/方法 | URL 路径映射 |
| `@GetMapping` | 方法 | GET 请求映射 |
| `@PostMapping` | 方法 | POST 请求映射 |
| `@Autowired` | 字段/构造器 | 依赖注入 |
| `@Service` | 服务类 | 标识业务服务组件 |
| `@Repository` / `@Mapper` | 数据访问类 | 标识数据访问组件 |
| `@Configuration` | 配置类 | 标识配置类 |
| `@Bean` | 方法 | 声明 Spring Bean |
| `@PathVariable` | 参数 | 获取 URL 路径参数 |
| `@RequestParam` | 参数 | 获取查询参数 |
| `@RequestBody` | 参数 | 获取请求体 JSON |
| `@RestControllerAdvice` | 类 | 全局异常处理 |
| `@ExceptionHandler` | 方法 | 异常处理方法 |

---

## 五、项目启动流程

```
1. 运行 ChargingStationApplication.main()
        ↓
2. @SpringBootApplication 触发自动配置
        ↓
3. 扫描 @Controller, @Service, @Mapper 等组件
        ↓
4. 创建 DataSource 连接池，连接数据库
        ↓
5. 初始化 MyBatis，加载 Mapper
        ↓
6. 启动内嵌 Tomcat，监听 8080 端口
        ↓
7. 等待 HTTP 请求
```

---

## 六、请求处理流程

```
HTTP 请求: GET /api/stations/1
        ↓
    Tomcat 接收请求
        ↓
    DispatcherServlet 分发
        ↓
    找到 ChargingStationController.getStationById()
        ↓
    调用 ChargingStationService.getStationById()
        ↓
    调用 ChargingStationMapper.selectById()
        ↓
    执行 SQL: SELECT * FROM charging_station WHERE id = 1
        ↓
    返回 ChargingStation 对象
        ↓
    封装为 ApiResponse<ChargingStation>
        ↓
    序列化为 JSON 响应
```

---

## 七、学习建议

1. **先理解三层架构**: Controller → Service → Mapper 的调用关系
2. **掌握核心注解**: @RestController, @Autowired, @Service 等
3. **理解依赖注入**: Spring 容器自动创建和管理对象
4. **熟悉 MyBatis**: SQL 映射和参数传递
5. **动手实践**: 尝试添加新的接口功能

---

## 八、扩展知识点

### RESTful API 设计规范

| HTTP 方法 | 操作 | URL 示例 |
|-----------|------|----------|
| GET | 查询 | `GET /stations/1` |
| POST | 创建 | `POST /stations` |
| PUT | 更新 | `PUT /stations/1` |
| DELETE | 删除 | `DELETE /stations/1` |

### 项目运行命令

```bash
# 编译项目
mvn clean package

# 运行项目
mvn spring-boot:run

# 或运行打包后的 jar
java -jar target/charging-station-api-1.0.0.jar
```
